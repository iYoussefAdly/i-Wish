package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Map;
import java.util.regex.Pattern;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;

import com.mycompany.iwishclient.navigation.SceneManager;

public class CreateAccountController {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final DateTimeFormatter SLASH_DATE_FORMAT =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter ISO_DATE_FORMAT =
            DateTimeFormatter.ISO_LOCAL_DATE;

    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private TextField displayNameField;

    @FXML
    private Label displayNameError;

    @FXML
    private TextField emailField;

    @FXML
    private Label emailError;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label passwordError;

    @FXML
    private TextField birthdateField;

    @FXML
    private Label birthdateError;

    @FXML
    private ToggleGroup avatars;

    private Map<Toggle, String> avatarNames;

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
    
    private final AuthService authService = new AuthService();
    @FXML
    private void initialize() {
        welcomeController.setSlogan("Let friends\nsurprise you");
        avatarNames = Map.of(
                giftButton, "gift",
                catButton, "cat",
                foxButton, "fox",
                pandaButton, "panda",
                rabbitButton, "rabbit",
                owlButton, "owl",
                penguinButton, "penguin",
                lionButton, "lion"
        );
        foxButton.setSelected(true);
        avatars.selectedToggleProperty().addListener((obs, previous, selected) -> showCheck(selected));
        showCheck(foxButton);

        clearOnEdit(displayNameField, displayNameError);
        clearOnEdit(emailField, emailError);
        clearOnEdit(passwordField, passwordError);
        clearOnEdit(birthdateField, birthdateError);
    }

    @FXML
    private void createAccount() {
        if (!validateForm()) {
            return;
        }
        String birthdateText = birthdateField.getText().trim();
        LocalDate birthdate = parseBirthdate(birthdateText);

        String response = authService.register(
                displayNameField.getText().trim(),
                emailField.getText().trim(),
                passwordField.getText(),
                birthdate,
                selectedAvatarName()
        );
        if (!"OK".equals(response)) {
            showFieldError(emailField, emailError, response);
            return;
        }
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

    private boolean validateForm() {
        boolean valid = true;

        String displayName = displayNameField.getText().trim();
        if (displayName.isEmpty()) {
            showFieldError(displayNameField, displayNameError, "Display name is required.");
            valid = false;
        } else if (displayName.length() > 80) {
            showFieldError(displayNameField, displayNameError, "Display name must be 80 characters or fewer.");
            valid = false;
        } else {
            clearFieldError(displayNameField, displayNameError);
        }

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
        } else if (password.length() < 8) {
            showFieldError(passwordField, passwordError, "Password must be at least 8 characters.");
            valid = false;
        } else {
            clearFieldError(passwordField, passwordError);
        }

        String birthdateText = birthdateField.getText().trim();
        if (birthdateText.isEmpty()) {
            showFieldError(birthdateField, birthdateError, "Birthdate is required.");
            valid = false;
        } else if (parseBirthdate(birthdateText) == null) {
            showFieldError(birthdateField, birthdateError, "Use DD / MM / YYYY (e.g. 14 / 03 / 2003).");
            valid = false;
        } else {
            clearFieldError(birthdateField, birthdateError);
        }

        return valid;
    }

    private LocalDate parseBirthdate(String input) {
        String normalized = input.replaceAll("\\s+", "");
        LocalDate parsed;
        try {
            parsed = LocalDate.parse(normalized, SLASH_DATE_FORMAT);
        } catch (DateTimeParseException ignored) {
            try {
                parsed = LocalDate.parse(normalized, ISO_DATE_FORMAT);
            } catch (DateTimeParseException ignoredToo) {
                return null;
            }
        }
        return parsed.isAfter(LocalDate.now()) ? null : parsed;
    }

    private String selectedAvatarName() {
        return avatarNames.getOrDefault(avatars.getSelectedToggle(), "fox");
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
