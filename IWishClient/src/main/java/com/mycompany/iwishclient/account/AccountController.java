package com.mycompany.iwishclient.account;

import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.auth.Session;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;

public class AccountController {

    private static final String[] AVATAR_NAMES = {
        "gift", "cat", "fox", "panda", "rabbit", "owl", "penguin", "lion"
    };
    private static final String[] AVATAR_LABELS = {
        "Gift", "Cat", "Fox", "Panda", "Rabbit", "Owl", "Penguin", "Lion"
    };
    private static final DateTimeFormatter DISPLAY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd / MM / yyyy");
    private static final DateTimeFormatter SLASH_DATE_FORMAT =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter ISO_DATE_FORMAT =
            DateTimeFormatter.ISO_LOCAL_DATE;

    @FXML
    private StackPane preview;
    @FXML
    private Label name;
    @FXML
    private Label feedbackLabel;
    @FXML
    private FlowPane choices;
    @FXML
    private Button saveButton;
    @FXML
    private Label fullNameValue;
    @FXML
    private Label emailValue;
    @FXML
    private TextField birthdateField;
    @FXML
    private Label birthdateError;
    @FXML
    private Label birthdateFeedbackLabel;
    @FXML
    private Button saveBirthdateButton;

    private final AccountService service = new AccountService();
    private final ToggleGroup avatars = new ToggleGroup();
    private ImageView previewImage;
    private String selectedAvatar;
    private Runnable onAvatarSaved;

    public void setOnAvatarSaved(Runnable onAvatarSaved) {
        this.onAvatarSaved = onAvatarSaved;
    }

    @FXML
    private void initialize() {
        User user = Session.getCurrentUser();
        if (user == null) {
            name.setText("Not signed in");
            saveButton.setDisable(true);
            saveBirthdateButton.setDisable(true);
            birthdateField.setDisable(true);
            return;
        }
        name.setText(user.displayName());
        previewImage = new ImageView();
        previewImage.setFitWidth(150);
        previewImage.setFitHeight(150);
        previewImage.setPreserveRatio(true);
        previewImage.setSmooth(true);
        preview.getChildren().setAll(previewImage);
        selectedAvatar = avatarName(user.avatar());

        avatars.selectedToggleProperty().addListener((obs, old, selected) -> {
            if (selected == null) {
                if (old != null) {
                    old.setSelected(true);
                }
                return;
            }
            selectedAvatar = (String) selected.getUserData();
            showPreview(selectedAvatar);
            hideLabel(feedbackLabel);
        });

        for (int i = 0; i < AVATAR_NAMES.length; i++) {
            String avatar = AVATAR_NAMES[i];
            ToggleButton button = new ToggleButton();
            button.setToggleGroup(avatars);
            button.setUserData(avatar);
            button.getStyleClass().add("avatar-choice-large");
            button.setAccessibleText("Use " + AVATAR_LABELS[i] + " avatar");
            ImageView icon = new ImageView(avatarImage(avatar));
            icon.setFitWidth(52);
            icon.setFitHeight(52);
            icon.setPreserveRatio(true);
            icon.setSmooth(true);
            icon.setMouseTransparent(true);
            button.setGraphic(icon);
            choices.getChildren().add(button);
            if (avatar.equals(selectedAvatar)) {
                avatars.selectToggle(button);
            }
        }
        if (avatars.getSelectedToggle() == null) {
            for (var node : choices.getChildren()) {
                if ("fox".equals(node.getUserData()) && node instanceof ToggleButton button) {
                    avatars.selectToggle(button);
                    selectedAvatar = "fox";
                    break;
                }
            }
        }
        showPreview(selectedAvatar);

        birthdateField.textProperty().addListener((obs, oldVal, newVal) -> {
            clearBirthdateError();
            hideLabel(birthdateFeedbackLabel);
        });
        loadProfileInfo(user);
    }

    @FXML
    private void save() {
        if (selectedAvatar == null) {
            return;
        }
        saveButton.setDisable(true);
        AccountService.AvatarUpdateResult result = service.updateAvatar(selectedAvatar);
        saveButton.setDisable(false);
        if (!result.ok()) {
            showFeedback(feedbackLabel, result.message(), true);
            return;
        }
        showFeedback(feedbackLabel, result.message(), false);
        if (onAvatarSaved != null) {
            onAvatarSaved.run();
        }
    }

    @FXML
    private void saveBirthdate() {
        hideLabel(birthdateFeedbackLabel);
        String raw = birthdateField.getText() == null ? "" : birthdateField.getText().trim();
        if (raw.isEmpty()) {
            showBirthdateError("Date of birth is required.");
            return;
        }
        LocalDate parsed = parseBirthdate(raw);
        if (parsed == null) {
            showBirthdateError("Use DD / MM / YYYY (e.g. 14 / 03 / 2003).");
            return;
        }
        clearBirthdateError();

        saveBirthdateButton.setDisable(true);
        AccountService.BirthdateUpdateResult result = service.updateBirthdate(parsed);
        saveBirthdateButton.setDisable(false);
        if (!result.ok()) {
            showFeedback(birthdateFeedbackLabel, result.message(), true);
            return;
        }
        if (result.birthdate() != null) {
            birthdateField.setText(result.birthdate().format(DISPLAY_DATE_FORMAT));
        }
        showFeedback(birthdateFeedbackLabel, result.message(), false);
    }

    private void loadProfileInfo(User user) {
        fullNameValue.setText(user.displayName());
        emailValue.setText("-");
        AccountService.ProfileInfoResult result = service.getProfile();
        if (!result.ok()) {
            showFeedback(birthdateFeedbackLabel, result.message(), true);
            return;
        }
        if (result.displayName() != null && !result.displayName().isBlank()) {
            fullNameValue.setText(result.displayName());
        }
        if (result.email() != null && !result.email().isBlank()) {
            emailValue.setText(result.email());
        }
        if (result.birthdate() != null) {
            birthdateField.setText(result.birthdate().format(DISPLAY_DATE_FORMAT));
        }
    }

    private static LocalDate parseBirthdate(String input) {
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

    private void showBirthdateError(String message) {
        if (!birthdateField.getStyleClass().contains("field-error")) {
            birthdateField.getStyleClass().add("field-error");
        }
        birthdateError.setText(message);
        birthdateError.setVisible(true);
        birthdateError.setManaged(true);
    }

    private void clearBirthdateError() {
        birthdateField.getStyleClass().remove("field-error");
        birthdateError.setVisible(false);
        birthdateError.setManaged(false);
    }

    private void showPreview(String avatar) {
        if (previewImage != null) {
            previewImage.setImage(avatarImage(avatar));
        }
    }

    private Image avatarImage(String avatar) {
        URL url = App.class.getResource("images/avatars/avatar-" + avatar + ".png");
        return url == null ? null : new Image(url.toExternalForm(), true);
    }

    private static String avatarName(Avatar avatar) {
        String current = avatar == null || avatar.name() == null
                ? "" : avatar.name().trim().toLowerCase(Locale.ROOT);
        for (String known : AVATAR_NAMES) {
            if (known.equals(current)) {
                return known;
            }
        }
        return "fox";
    }

    private void showFeedback(Label label, String message, boolean error) {
        label.setText(message == null ? "" : message);
        label.setStyle(error ? "-fx-text-fill: #d32f2f;" : "-fx-text-fill: #2e7d32;");
        label.setVisible(true);
        label.setManaged(true);
    }

    private void hideLabel(Label label) {
        label.setVisible(false);
        label.setManaged(false);
    }
}
