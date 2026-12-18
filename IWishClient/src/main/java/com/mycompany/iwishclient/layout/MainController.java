package com.mycompany.iwishclient.layout;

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

    /**
     * Replaces whatever is currently shown in the content area.
     * Feature screens should be loaded through this method later.
     */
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
    
    private void navigate(String destination) {
    if ("Sara's birthday".equals(destination)) {
        showFriendWishList();
    } else {
        showPlaceholder(destination);
    }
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
