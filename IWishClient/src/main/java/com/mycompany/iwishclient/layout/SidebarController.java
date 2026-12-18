package com.mycompany.iwishclient.layout;

import java.io.IOException;
import java.util.function.Consumer;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

import com.mycompany.iwishclient.navigation.SceneManager;

public class SidebarController {

    @FXML
    private Button myWishListButton;

    @FXML
    private Button findFriendsButton;

    @FXML
    private Button saraButton;

    @FXML
    private HBox userArea;

    private Consumer<String> onNavigate;

    public void setOnNavigate(Consumer<String> onNavigate) {
        this.onNavigate = onNavigate;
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
