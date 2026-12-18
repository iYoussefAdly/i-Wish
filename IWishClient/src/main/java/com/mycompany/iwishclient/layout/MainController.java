package com.mycompany.iwishclient.layout;

import com.mycompany.iwishclient.navigation.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import java.io.IOException;
import com.mycompany.iwishclient.navigation.SceneManager;
public class MainController {

    @FXML
    private Label pageTitle;

    @FXML
    private StackPane contentHost;

    @FXML
    private SidebarController sidebarController;

    @FXML
    private ConnectionBannerController connectionBannerController;

    @FXML
    private void initialize() {
        sidebarController.setOnNavigate(this::navigate);
        sidebarController.selectMyWishList();
    }

    private void navigate(String destination) {
        if("Find friends".equals(destination)) {
            pageTitle.setText("Find friends");
            try {
                loadContent(SceneManager.load("fxml/features/friends/friends.fxml"));  
            }catch (java.io.IOException ex) {
                throw new IllegalStateException("annot load Find friends screen", ex);
            }
        } else if ("Sara's birthday".equals(destination)) {
            showFriendWishList();
        } else {
            showPlaceholder(destination);
        }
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
        showPlaceholder("Notifications");
    }

    private void showPlaceholder(String title) {
        pageTitle.setText(title);
        loadContent(new StackPane());
    }
    

private void showFriendWishList() {
    pageTitle.setText("Sara's birthday");
    try {
        loadContent(SceneManager.load("fxml/features/friends/friend-wishlist.fxml"));
    } catch (IOException ex) {
        throw new IllegalStateException("Could not load friend wish list", ex);
    }
}
}
