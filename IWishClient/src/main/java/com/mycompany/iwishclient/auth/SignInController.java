package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.util.regex.Pattern;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.GridPane;

import com.mycompany.iwishclient.navigation.SceneManager;
import com.mycompany.iwishclient.network.ServerConnection;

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

    @FXML
    private Label serverHost;

    private final AuthService authService = new AuthService();

    @FXML
    private void initialize() {
        welcomeController.setSlogan("Good friends make wishes come true");
        serverHost.setText(ServerConnection.addressLabel());
        emailField.requestFocus();
        clearOnEdit(emailField, emailError);
        clearOnEdit(passwordField, passwordError);
    }

    @FXML
    private void changeServer() {
        TextField hostField = new TextField(ServerConnection.configuredHost());
        hostField.setPromptText("127.0.0.1");
        TextField portField = new TextField(String.valueOf(ServerConnection.configuredPort()));
        portField.setPromptText("5005");
        portField.setPrefColumnCount(5);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(12, 10, 6, 10));
        grid.add(new Label("Host"), 0, 0);
        grid.add(hostField, 1, 0);
        grid.add(new Label("Port"), 0, 1);
        grid.add(portField, 1, 1);

        ButtonType saveType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Server address");
        dialog.setHeaderText("Connect to a different server");
        dialog.setResizable(false);
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(saveType, ButtonType.CANCEL);
        if (serverHost.getScene() != null) {
            dialog.initOwner(serverHost.getScene().getWindow());
            dialog.getDialogPane().getStylesheets().addAll(serverHost.getScene().getStylesheets());
        }

        Node saveButton = dialog.getDialogPane().lookupButton(saveType);
        Runnable validate = () -> {
            String host = hostField.getText() == null ? "" : hostField.getText().trim();
            Integer port = parsePort(portField.getText());
            saveButton.setDisable(host.isEmpty() || host.chars().anyMatch(Character::isWhitespace) || port == null);
        };
        hostField.textProperty().addListener((obs, old, value) -> validate.run());
        portField.textProperty().addListener((obs, old, value) -> validate.run());
        validate.run();

        dialog.showAndWait().ifPresent(result -> {
            if (result != saveType) {
                return;
            }
            Integer port = parsePort(portField.getText());
            if (port != null && ServerConnection.setConfiguredAddress(hostField.getText(), port)) {
                serverHost.setText(ServerConnection.addressLabel());
            }
        });
    }

    private static Integer parsePort(String text) {
        String value = text == null ? "" : text.trim();
        try {
            int port = Integer.parseInt(value);
            return port >= 1 && port <= 65535 ? port : null;
        } catch (NumberFormatException ex) {
            return null;
        }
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