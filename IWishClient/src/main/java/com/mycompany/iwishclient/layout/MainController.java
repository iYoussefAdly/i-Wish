package com.mycompany.iwishclient.layout;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.feature.catalog.CatalogController;
import com.mycompany.iwishclient.feature.wishlist.MyWishListController;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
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
    private void initialize() {
        sidebarController.setOnNavigate(this::navigate);
        sidebarController.selectMyWishList();
    }

    /**
     * Replaces whatever is currently shown in the content area.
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

    private void navigate(String title) {
        if (MY_WISH_LIST.equals(title)) {
            showMyWishList();
        } else {
            showPlaceholder(title);
        }
    }

    private void showPlaceholder(String title) {
        pageTitle.setText(title);
        loadContent(new StackPane());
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