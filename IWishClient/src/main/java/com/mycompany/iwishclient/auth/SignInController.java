package com.mycompany.iwishclient.auth;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import com.mycompany.iwishclient.navigation.SceneManager;

public class SignInController {

    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    private final AuthService authService = new AuthService();

    @FXML
    private void initialize() {
        welcomeController.setSlogan("Good friends make wishes come true");
        emailField.requestFocus();
    }

    @FXML
    private void signIn() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        if (email.isEmpty() || password.isEmpty()) {
            showError("Please enter your email and password.");
            return;
        }
        String response = authService.login(email, password);
        if (!"OK".equals(response)) {
            showError(response);
            return;
        }
        clearError();
        open(SceneManager::showMain);
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void clearError() {
        errorLabel.setText("");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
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
