package com.mycompany.iwishclient.layout;

import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.chat.ChatService;
import com.mycompany.iwishclient.friend.FindFriendsController;
import com.mycompany.iwishclient.friend.FriendService;
import java.io.IOException;
import java.net.URL;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import com.mycompany.iwishclient.navigation.SceneManager;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import com.mycompany.iwishclient.friend.FriendEvents;
import java.util.function.BiConsumer;

public class SidebarController {

    @FXML
    private Button myWishListButton;

    @FXML
    private Button findFriendsButton;

    @FXML
    private HBox userArea;

    @FXML
    private VBox friendsList;

    private Consumer<String> onNavigate;
    @FXML
    private ImageView userAvatar;

    @FXML
    private Label userNameLabel;

    @FXML
    private Button chatsButton;

    @FXML
    private void openChats() {
        selectNav(chatsButton);
        navigate("Chats");
    }

    @FXML
    private Label chatsBadge;
    @FXML
    private Label requestsBadge;

    private void updateRequestsBadge() {
        String requests = friendService.listRequests();
        int count = requests.isEmpty() ? 0 : requests.split(",").length;
        requestsBadge.setText(count > 99 ? "99+" : String.valueOf(count));
        requestsBadge.setVisible(count > 0);
        requestsBadge.setManaged(count > 0);
    }

    private final ChatService chatService = new ChatService();
    private final ChangeListener<String> onChatMessage = (obs, old, value) -> updateChatsBadge();
    private final ChangeListener<Number> onChatRead = (obs, old, value) -> updateChatsBadge();
    private BiConsumer<Long, String> onOpenFriendWishList;

    private void updateChatsBadge() {
        int count = chatService.unreadTotal();
        chatsBadge.setText(count > 99 ? "99+" : String.valueOf(count));
        chatsBadge.setVisible(count > 0);
        chatsBadge.setManaged(count > 0);
    }

    public void setOnNavigate(Consumer<String> onNavigate) {
        this.onNavigate = onNavigate;
    }

    private final FriendService friendService = new FriendService();

    @FXML
    private void initialize() {
        loadCurrentUser();
        loadFriends();
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onFriendsChanged));
        FriendEvents.start();
        FriendEvents.MESSAGE.addListener(new WeakChangeListener<>(onChatMessage));
        FriendEvents.READS.addListener(new WeakChangeListener<>(onChatRead));
        updateChatsBadge();
    }

    private final ChangeListener<Number> onFriendsChanged = (obs, old, value) -> loadFriends();

    public void refreshUser() {
        loadCurrentUser();
    }

    private void loadCurrentUser() {
        User user = Session.getCurrentUser();
        if (user == null) {
            return;
        }
        userNameLabel.setText(user.displayName());
        if (user.avatar() != null && user.avatar().image() != null) {
            URL avatarUrl = App.class.getResource(user.avatar().image());
            if (avatarUrl != null) {
                userAvatar.setImage(new Image(avatarUrl.toExternalForm()));
            }
        }
    }

    private void loadFriends() {
        updateRequestsBadge();
        friendsList.getChildren().clear();

        String response = friendService.listFriends();
        if (response.isEmpty()) {
            friendsList.getChildren().add(new Label("No friends yet."));
            return;
        }

        for (String friend : response.split(",")) {
            String[] parts = friend.split(":");
            addFriendItem(Long.parseLong(parts[0]), parts[1], Integer.parseInt(parts[2]),
                    parts.length > 3 && parts[3].equals("1"));
        }
    }

    private void addFriendItem(long friendId, String name, int avatarId, boolean online) {
        String path = "/com/mycompany/iwishclient/images/avatars/avatar-"
                + FindFriendsController.AVATARS[avatarId - 1] + ".png";
        ImageView avatar = new ImageView(new Image(App.class.getResource(path).toExternalForm()));
        avatar.setFitWidth(28);
        avatar.setFitHeight(28);
        avatar.setPreserveRatio(true);
        Button item = new Button(name);
        item.setGraphic(FindFriendsController.withStatus(avatar, online));
        item.setMaxWidth(Double.MAX_VALUE);
        item.setAlignment(Pos.CENTER_LEFT);
        item.getStyleClass().add("friend-item");
        item.setOnAction(e -> openFriendWishList(item, friendId, name));
        friendsList.getChildren().add(item);
    }

    @FXML
    private void openMyWishList() {
        selectNav(myWishListButton);
        navigate("My wish list");
    }

    @FXML
    private void openFindFriends() {
        selectNav(findFriendsButton);
        navigate("Find friends");
    }

    @FXML
    private void openProfile() {
        clearSelection();
        userArea.getStyleClass().add("user-area-selected");
        navigate("Profile");
    }

    @FXML
    private void logout() {
        User user = Session.getCurrentUser();
        var connection = Session.getServerConnection();
        if (user != null && connection != null) {
            try {
                connection.sendLine("AUTH_LOGOUT|" + user.displayName());
            } catch (IOException ignored) {
            }
        }

        FriendEvents.stop();
        Session.clear();
        try {
            SceneManager.showSignIn();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    public void selectMyWishList() {
        openMyWishList();
    }

    public void clearSelection() {
        myWishListButton.getStyleClass().remove("nav-item-selected");
        findFriendsButton.getStyleClass().remove("nav-item-selected");
        userArea.getStyleClass().remove("user-area-selected");
        chatsButton.getStyleClass().remove("nav-item-selected");
        friendsList.getChildren().forEach(node -> node.getStyleClass().remove("friend-item-selected"));
    }

    private void selectNav(Button button) {
        clearSelection();
        if (!button.getStyleClass().contains("nav-item-selected")) {
            button.getStyleClass().add("nav-item-selected");
        }
    }

    private void navigate(String destination) {
        if (onNavigate != null) {
            onNavigate.accept(destination);
        }
    }

    @FXML
    private void openFriendWishList(Button item, long friendId, String name) {
        clearSelection();
        item.getStyleClass().add("friend-item-selected");
        if (onOpenFriendWishList != null) {
            onOpenFriendWishList.accept(friendId, name);
        }
    }

    public void setOnOpenFriendWishList(BiConsumer<Long, String> handler) {
        this.onOpenFriendWishList = handler;
    }
}
