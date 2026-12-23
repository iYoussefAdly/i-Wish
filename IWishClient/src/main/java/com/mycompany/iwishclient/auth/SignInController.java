package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.util.regex.Pattern;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;

import com.mycompany.iwishclient.navigation.SceneManager;

public class SignInController {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private TextField emailField;

    @FXML
    private Label emailError;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label passwordError;

    private final AuthService authService = new AuthService();

    @FXML
    private void initialize() {
        welcomeController.setSlogan("Good friends make wishes come true");
        emailField.requestFocus();
        clearOnEdit(emailField, emailError);
        clearOnEdit(passwordField, passwordError);
    }

    @FXML
    private void signIn() {
        if (!validateForm()) {
            return;
        }
        String response = authService.login(emailField.getText().trim(), passwordField.getText());
        if (!"OK".equals(response)) {
            showFieldError(passwordField, passwordError, response);
            return;
        }
        open(SceneManager::showMain);
    }
        private boolean validateForm() {
        boolean valid = true;

        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            showFieldError(emailField, emailError, "Email is required.");
            valid = false;
        } else if (email.length() > 190 || !EMAIL_PATTERN.matcher(email).matches()) {
            showFieldError(emailField, emailError, "Enter a valid email address.");
            valid = false;
        } else {
            clearFieldError(emailField, emailError);
        }

        String password = passwordField.getText();
        if (password.isEmpty()) {
            showFieldError(passwordField, passwordError, "Password is required.");
            valid = false;
        } else {
            clearFieldError(passwordField, passwordError);
        }

        return valid;
    }

    private void clearOnEdit(TextInputControl field, Label errorLabel) {
        field.textProperty().addListener((obs, oldVal, newVal) -> clearFieldError(field, errorLabel));
    }

    private void showFieldError(TextInputControl field, Label errorLabel, String message) {
        if (!field.getStyleClass().contains("field-error")) {
            field.getStyleClass().add("field-error");
        }
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void clearFieldError(TextInputControl field, Label errorLabel) {
        field.getStyleClass().remove("field-error");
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
