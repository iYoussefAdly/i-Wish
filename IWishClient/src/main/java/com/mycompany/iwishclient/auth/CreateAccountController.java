package com.mycompany.iwishclient.auth;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;

import com.mycompany.iwishclient.navigation.SceneManager;

public class CreateAccountController {

    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private ToggleGroup avatars;

    @FXML
    private ToggleButton giftButton;

    @FXML
    private ToggleButton catButton;

    @FXML
    private ToggleButton foxButton;

    @FXML
    private ToggleButton pandaButton;

    @FXML
    private ToggleButton rabbitButton;

    @FXML
    private ToggleButton owlButton;

    @FXML
    private ToggleButton penguinButton;

    @FXML
    private ToggleButton lionButton;

    @FXML
    private StackPane giftCheck;

    @FXML
    private StackPane catCheck;

    @FXML
    private StackPane foxCheck;

    @FXML
    private StackPane pandaCheck;

    @FXML
    private StackPane rabbitCheck;

    @FXML
    private StackPane owlCheck;

    @FXML
    private StackPane penguinCheck;

    @FXML
    private StackPane lionCheck;

    @FXML
    private void initialize() {
        welcomeController.setSlogan("Let friends\nsurprise you");
        foxButton.setSelected(true);
        avatars.selectedToggleProperty().addListener((obs, previous, selected) -> showCheck(selected));
        showCheck(foxButton);
    }

    @FXML
    private void createAccount() {
        open(SceneManager::showMain);
    }

    @FXML
    private void openSignIn() {
        open(SceneManager::showSignIn);
    }

    private void showCheck(Toggle selected) {
        giftCheck.setVisible(selected == giftButton);
        catCheck.setVisible(selected == catButton);
        foxCheck.setVisible(selected == foxButton);
        pandaCheck.setVisible(selected == pandaButton);
        rabbitCheck.setVisible(selected == rabbitButton);
        owlCheck.setVisible(selected == owlButton);
        penguinCheck.setVisible(selected == penguinButton);
        lionCheck.setVisible(selected == lionButton);
    }

    private void open(Screen screen) {
        try {
            screen.show();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    @FunctionalInterface
    private interface Screen {
        void show() throws IOException;
    }
}
