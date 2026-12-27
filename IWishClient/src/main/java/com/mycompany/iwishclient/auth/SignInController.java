package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.util.regex.Pattern;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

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
        Stage dialog = new Stage(StageStyle.TRANSPARENT);
        dialog.setTitle("Server address");
        dialog.initModality(Modality.WINDOW_MODAL);
        if (serverHost.getScene() != null) {
            dialog.initOwner(serverHost.getScene().getWindow());
        }

        SVGPath serverGlyph = new SVGPath();
        serverGlyph.setContent(
                "M19 15v4H5v-4h14m1-2H4c-.55 0-1 .45-1 1v6c0 .55.45 1 1 1h16c.55 0 1-.45 1-1v-6c0-.55-.45-1-1-1z"
                + "M7 18.5c-.82 0-1.5-.67-1.5-1.5s.68-1.5 1.5-1.5 1.5.67 1.5 1.5-.67 1.5-1.5 1.5z"
                + "M19 5v4H5V5h14m1-2H4c-.55 0-1 .45-1 1v6c0 .55.45 1 1 1h16c.55 0 1-.45 1-1V4c0-.55-.45-1-1-1z"
                + "M7 8.5c-.82 0-1.5-.67-1.5-1.5S6.18 5.5 7 5.5 8.5 6.17 8.5 7 7.83 8.5 7 8.5z");
        serverGlyph.getStyleClass().add("server-dialog-icon-glyph");
        serverGlyph.setScaleX(0.85);
        serverGlyph.setScaleY(0.85);

        StackPane iconBadge = new StackPane(serverGlyph);
        iconBadge.getStyleClass().add("server-dialog-icon");

        Label title = new Label("Server address");
        title.getStyleClass().add("server-dialog-title");
        Label subtitle = new Label("Connect to a different server");
        subtitle.getStyleClass().add("server-dialog-subtitle");
        VBox titleBox = new VBox(1, title, subtitle);
        HBox.setHgrow(titleBox, Priority.ALWAYS);

        Button closeButton = new Button("✕");
        closeButton.getStyleClass().add("dialog-close");
        closeButton.setFocusTraversable(false);
        closeButton.setOnAction(e -> dialog.close());

        HBox header = new HBox(12, iconBadge, titleBox, closeButton);
        header.setAlignment(Pos.CENTER_LEFT);

        Region divider = new Region();
        divider.getStyleClass().add("server-dialog-divider");

        TextField hostField = new TextField(ServerConnection.configuredHost());
        hostField.setPromptText("127.0.0.1");
        Label hostLabel = new Label("Host or IP address");
        hostLabel.getStyleClass().add("field-label");
        VBox hostGroup = new VBox(hostLabel, hostField);
        hostGroup.getStyleClass().add("field");
        HBox.setHgrow(hostGroup, Priority.ALWAYS);

        TextField portField = new TextField(String.valueOf(ServerConnection.configuredPort()));
        portField.setPromptText("5005");
        Label portLabel = new Label("Port");
        portLabel.getStyleClass().add("field-label");
        VBox portGroup = new VBox(portLabel, portField);
        portGroup.getStyleClass().add("field");
        portGroup.setMinWidth(112);
        portGroup.setPrefWidth(112);
        portGroup.setMaxWidth(112);

        HBox fieldsRow = new HBox(12, hostGroup, portGroup);
        fieldsRow.setAlignment(Pos.TOP_LEFT);

        Label helperLabel = new Label("Default local server is 127.0.0.1 : 5005");
        helperLabel.getStyleClass().add("field-help");
        helperLabel.setWrapText(true);

        Button cancelButton = new Button("Cancel");
        cancelButton.getStyleClass().add("button-secondary");
        cancelButton.setCancelButton(true);
        cancelButton.setOnAction(e -> dialog.close());

        Button saveButton = new Button("Save");
        saveButton.getStyleClass().add("button-primary");
        saveButton.setDefaultButton(true);
        saveButton.setOnAction(e -> {
            Integer port = parsePort(portField.getText());
            if (port != null && ServerConnection.setConfiguredAddress(hostField.getText(), port)) {
                serverHost.setText(ServerConnection.addressLabel());
                dialog.close();
            }
        });

        HBox actions = new HBox(10, cancelButton, saveButton);
        actions.setAlignment(Pos.CENTER_RIGHT);
        actions.getStyleClass().add("server-dialog-actions");

        Runnable validate = () -> {
            String host = hostField.getText() == null ? "" : hostField.getText().trim();
            boolean hostInvalid = host.isEmpty() || host.chars().anyMatch(Character::isWhitespace);
            Integer port = parsePort(portField.getText());
            boolean portInvalid = port == null;

            toggleFieldError(hostField, hostInvalid);
            toggleFieldError(portField, portInvalid);
            saveButton.setDisable(hostInvalid || portInvalid);

            if (hostInvalid) {
                helperLabel.setText("Enter a valid host or IP address without spaces.");
                if (!helperLabel.getStyleClass().contains("field-help-error")) {
                    helperLabel.getStyleClass().add("field-help-error");
                }
            } else if (portInvalid) {
                helperLabel.setText("Port must be a number between 1 and 65535.");
                if (!helperLabel.getStyleClass().contains("field-help-error")) {
                    helperLabel.getStyleClass().add("field-help-error");
                }
            } else {
                helperLabel.setText("Default local server is 127.0.0.1 : 5005");
                helperLabel.getStyleClass().remove("field-help-error");
            }
        };
        hostField.textProperty().addListener((obs, old, value) -> validate.run());
        portField.textProperty().addListener((obs, old, value) -> validate.run());
        validate.run();

        VBox card = new VBox(header, divider, fieldsRow, helperLabel, actions);
        card.getStyleClass().addAll("dialog", "server-dialog");
        card.setPrefWidth(420);
        card.setMaxWidth(420);

        double[] dragOffset = new double[2];
        card.setOnMousePressed(e -> {
            dragOffset[0] = e.getSceneX();
            dragOffset[1] = e.getSceneY();
        });
        card.setOnMouseDragged(e -> {
            dialog.setX(e.getScreenX() - dragOffset[0]);
            dialog.setY(e.getScreenY() - dragOffset[1]);
        });

        StackPane root = new StackPane(card);
        root.setPadding(new Insets(24));
        root.setStyle("-fx-background-color: transparent;");

        Scene scene = new Scene(root, Color.TRANSPARENT);
        if (serverHost.getScene() != null) {
            scene.getStylesheets().addAll(serverHost.getScene().getStylesheets());
        }
        dialog.setScene(scene);
        Platform.runLater(() -> {
            hostField.requestFocus();
            hostField.selectAll();
        });
        dialog.showAndWait();
    }

    private static void toggleFieldError(TextField field, boolean invalid) {
        if (invalid) {
            if (!field.getStyleClass().contains("field-error")) {
                field.getStyleClass().add("field-error");
            }
        } else {
            field.getStyleClass().remove("field-error");
        }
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