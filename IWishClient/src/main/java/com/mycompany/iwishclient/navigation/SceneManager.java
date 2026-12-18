package com.mycompany.iwishclient.navigation;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.gift.GiftReceivedController;

/**
 * Switches top-level scenes. Sign in and create account are full screens.
 * Gift received will later be another full screen with no sidebar.
 */
public final class SceneManager {

    public static final double DEFAULT_WIDTH = 1280;
    public static final double DEFAULT_HEIGHT = 800;

    private static Stage stage;

    private SceneManager() {
    }

    public static void init(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("i-Wish");
        stage.setMinWidth(1024);
        stage.setMinHeight(680);
    }

    public static void showSignIn() throws IOException {
        switchScene(load("fxml/auth/sign-in.fxml"));
    }

    public static void showCreateAccount() throws IOException {
        switchScene(load("fxml/auth/create-account.fxml"));
    }

    public static void showMain() throws IOException {
        switchScene(load("fxml/layout/main.fxml"));
    }

    /**
     * Shows the full screen celebration (no sidebar) after a friend's wish is
     * fully funded.
     */
    public static void showGiftReceived(String wishTitle) throws IOException {
        URL url = App.class.getResource("fxml/features/gift/gift-received.fxml");
        if (url == null) {
            throw new IOException("FXML resource not found: fxml/features/gift/gift-received.fxml");
        }
        FXMLLoader loader = new FXMLLoader(url);
        Parent root = loader.load();
        loader.<GiftReceivedController>getController().setWishTitle(wishTitle);
        switchScene(root);
    }

    public static void switchScene(Parent root) {
        if (stage == null) {
            throw new IllegalStateException("SceneManager.init must be called before switching scenes.");
        }
        Scene scene = stage.getScene();
        if (scene == null) {
            scene = new Scene(root, DEFAULT_WIDTH, DEFAULT_HEIGHT);
            scene.getStylesheets().add(stylesheet());
            stage.setScene(scene);
        } else {
            if (!scene.getStylesheets().contains(stylesheet())) {
                scene.getStylesheets().add(stylesheet());
            }
            scene.setRoot(root);
        }
        stage.show();
    }

    public static Parent load(String resourcePath) throws IOException {
        URL url = App.class.getResource(resourcePath);
        if (url == null) {
            throw new IOException("FXML resource not found: " + resourcePath);
        }
        return new FXMLLoader(url).load();
    }

    private static String stylesheet() {
        URL css = App.class.getResource("css/style.css");
        if (css == null) {
            throw new IllegalStateException("Stylesheet not found: css/style.css");
        }
        return css.toExternalForm();
    }
}
