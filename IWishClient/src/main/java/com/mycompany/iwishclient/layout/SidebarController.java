package com.mycompany.iwishclient.layout;

import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.auth.AuthService;
import com.mycompany.iwishclient.friend.FriendService;
import java.io.IOException;
import java.net.URL;
import java.util.Locale;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import com.mycompany.iwishclient.navigation.SceneManager;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class SidebarController {

    @FXML
    private Button myWishListButton;

    @FXML
    private Button findFriendsButton;

    @FXML
    private Button saraButton;

    @FXML
    private HBox userArea;
    
    @FXML
    private VBox friendsList;

    private Consumer<String> onNavigate;
    @FXML
    private VBox secretChatList;
    @FXML
    private ImageView userAvatar;

    @FXML
    private Label userNameLabel;
    
    public void setOnNavigate(Consumer<String> onNavigate) {
        this.onNavigate = onNavigate;
    }
    
    private final FriendService friendService = new FriendService();
    
    @FXML
    private void initialize() {
        loadCurrentUser();
        loadFriends();
    }

    private void loadCurrentUser() {
        User user = AuthService.getCurrentUser();
        if (user == null) {
            return;
        }
        if (userNameLabel != null && user.displayName() != null && !user.displayName().isBlank()) {
            userNameLabel.setText(user.displayName());
        }
        URL avatarUrl = resolveAvatarUrl(user.avatar());
        if (avatarUrl != null) {
            userAvatar.setImage(new Image(avatarUrl.toExternalForm()));
        }
    }

    private URL resolveAvatarUrl(Avatar avatar) {
        if (avatar != null) {
            String image = avatar.image();
            if (image != null && !image.isBlank()) {
                String trimmed = image.trim();
                URL direct = App.class.getResource(trimmed.startsWith("/")
                        ? trimmed
                        : "/com/mycompany/iwishclient/images/avatars/" + trimmed);
                if (direct != null) {
                    return direct;
                }
            }
            String name = avatar.name();
            if (name != null && !name.isBlank()) {
                URL byName = App.class.getResource(
                        "/com/mycompany/iwishclient/images/avatars/avatar-"
                                + name.trim().toLowerCase(Locale.ROOT) + ".png");
                if (byName != null) {
                    return byName;
                }
            }
        }
        return App.class.getResource("/com/mycompany/iwishclient/images/avatars/avatar-gift.png");
    }
    
    private void loadFriends() {
        friendService.listFriends();
        //this line for test :)
        addFriendItem(1L, "Mona");
    }
    
    private void addFriendItem(long friendId, String name) {
        ImageView avatar = new ImageView(new Image(
        App.class.getResource("/com/mycompany/iwishclient/images/avatars/avatar-rabbit.png").toExternalForm()));
        avatar.setFitWidth(28);
        avatar.setFitHeight(28);
        avatar.setPreserveRatio(true);
        Button item = new Button(name);
        item.setGraphic(avatar);
        item.setMaxWidth(Double.MAX_VALUE);
        item.setAlignment(Pos.CENTER_LEFT);
        item.getStyleClass().add("friend-item");
        // open friend's wish list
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
    private void logout(MouseEvent event) {
        event.consume();
        AuthService.clearSession();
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
        saraButton.getStyleClass().remove("friend-item-selected");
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
    private void openFriendWishList() {
        clearSelection();
        if (!saraButton.getStyleClass().contains("friend-item-selected")) {
            saraButton.getStyleClass().add("friend-item-selected");
        }
        navigate("Sara's birthday");
    }
}
