package com.mycompany.iwishclient.auth;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import com.mycompany.iwishclient.navigation.SceneManager;

public class SignInController {

    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private TextField emailField;

    @FXML
    private void initialize() {
        welcomeController.setSlogan("Good friends make wishes come true");
        emailField.requestFocus();
    }

    @FXML
    private void signIn() {
        open(SceneManager::showMain);
    }

    @FXML
    private void openCreateAccount() {
        open(SceneManager::showCreateAccount);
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
