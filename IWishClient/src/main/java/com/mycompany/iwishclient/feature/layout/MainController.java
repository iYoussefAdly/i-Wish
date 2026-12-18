package com.mycompany.iwishclient.layout;

import java.io.IOException;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.catalog.CatalogController;
import com.mycompany.iwishclient.wishlist.MyWishListController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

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
        sidebarController.setOnNavigate(destination -> {
            if (destination.equals("My wish list")) {
                showMyWishList();
            } else {
                showPlaceholder(destination);
            }
        });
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

    private void showMyWishList() {
        pageTitle.setText("My wish list");
        FXMLLoader loader = load("my-wish-list");
        loader.<MyWishListController>getController().setOnAddWish(this::showCatalog);
    }

    private void showCatalog() {
        pageTitle.setText("Choose a gift to wish for");
        FXMLLoader loader = load("catalog");
        loader.<CatalogController>getController().setOnBack(this::showMyWishList);
    }

    private FXMLLoader load(String name) {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("fxml/features/" + name + ".fxml"));
        try {
            Node content = loader.load();
            loadContent(content);
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
        return loader;
    }
}
