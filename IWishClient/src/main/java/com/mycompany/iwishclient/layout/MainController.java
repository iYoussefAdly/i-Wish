package com.mycompany.iwishclient.layout;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.account.AccountController;
import com.mycompany.iwishclient.chat.ChatTabsController;
import com.mycompany.iwishclient.feature.catalog.CatalogController;
import com.mycompany.iwishclient.feature.wishlist.MyWishListController;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendWishListController;
import com.mycompany.iwishclient.navigation.SceneManager;
import com.mycompany.iwishclient.notification.NotificationService;
import java.io.IOException;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class MainController {

    private static final String MY_WISH_LIST = "My wish list";

    @FXML
    private Label pageTitle;

    @FXML
    private StackPane contentHost;

    @FXML
    private SidebarController sidebarController;

    @FXML
    private ConnectionBannerController connectionBannerController;

    @FXML
    private BorderPane shell;

    @FXML
    private Label bellBadge;

    @FXML
    private void initialize() {
        sidebarController.setOnNavigate(this::navigate);
        sidebarController.setOnOpenFriendWishList(this::showFriendWishList);
        sidebarController.selectMyWishList();

        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onChange));
        FriendEvents.ONLINE.addListener(new WeakChangeListener<>(onOnline));
        onConnection(FriendEvents.ONLINE.get());
        updateBadge();
    }

    private final NotificationService notificationService = new NotificationService();
    private final ChangeListener<Number> onChange = (obs, old, value) -> updateBadge();
    private final ChangeListener<Boolean> onOnline = (obs, old, online) -> onConnection(online);

    private void onConnection(boolean online) {
        shell.setDisable(!online);
        if (online) {
            connectionBannerController.hide();
        } else {
            connectionBannerController.show();
        }
    }

    private void updateBadge() {
        int count = notificationService.countUnreadNotifications();
        bellBadge.setText(count > 9 ? "9+" : String.valueOf(count));
        bellBadge.setVisible(count > 0);
        bellBadge.setManaged(count > 0);
    }

    public void loadContent(Node content) {
        contentHost.getChildren().setAll(content);
    }

    public ConnectionBannerController getConnectionBanner() {
        return connectionBannerController;
    }

    @FXML
    private void openNotifications() {
        sidebarController.clearSelection();
        pageTitle.setText("Notifications");
        try {
            loadContent(SceneManager.load("fxml/features/notification/notifications.fxml"));
        } catch (IOException ex) {
            throw new IllegalStateException("Could not load Notifications screen", ex);
        }
    }

    private void navigate(String destination) {
        if (MY_WISH_LIST.equals(destination)) {
            showMyWishList();
        } else if ("Find friends".equals(destination)) {
            pageTitle.setText("Find friends");
            try {
                loadContent(SceneManager.load("fxml/features/friends/friends.fxml"));
            } catch (IOException ex) {
                throw new IllegalStateException("Could not load Find friends screen", ex);
            }
        } else if ("Chats".equals(destination)) {
            pageTitle.setText("Chats");
            FXMLLoader loader = load("chat", "chat-tabs");
            loader.<ChatTabsController>getController().showFriends();

        } else if ("Profile".equals(destination)) {
            pageTitle.setText("Profile");
            FXMLLoader loader = load("account", "account");
            loader.<AccountController>getController().setOnAvatarSaved(sidebarController::refreshUser);

        } else {
            showPlaceholder(destination);
        }
    }

    private void showPlaceholder(String title) {
        pageTitle.setText(title);
        loadContent(new StackPane());
    }

    private void showFriendWishList(long friendId, String friendName) {
        pageTitle.setText(friendName + "'s wish list");
        FXMLLoader loader = load("friends", "friend-wishlist");
        FriendWishListController controller = loader.getController();
        controller.setOnWishCompleted(this::showCelebrationVideo);
        controller.setFriend(friendId, friendName);
    }

    private void showCelebrationVideo(String wishTitle) {
        try {
            SceneManager.showCelebrationVideo(wishTitle);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not load the celebration video screen", ex);
        }
    }

    private void showMyWishList() {
        pageTitle.setText(MY_WISH_LIST);
        FXMLLoader loader = load("wishlist", "my-wish-list");
        loader.<MyWishListController>getController().setOnAddWish(this::showCatalog);
    }

    private void showCatalog() {
        pageTitle.setText("Choose a gift to wish for");
        FXMLLoader loader = load("catalog", "catalog");
        loader.<CatalogController>getController().setOnBack(this::showMyWishList);
    }

    private FXMLLoader load(String feature, String name) {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("fxml/features/" + feature + "/" + name + ".fxml"));
        try {
            Node content = loader.load();
            loadContent(content);
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
        return loader;
    }
}
