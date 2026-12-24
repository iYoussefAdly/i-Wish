package com.mycompany.iwishclient.account;

import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.auth.Session;
import java.net.URL;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
            return;
        }
        name.setText(user.displayName());
        previewImage = new ImageView();
        previewImage.setFitWidth(150);
        previewImage.setFitHeight(150);
        previewImage.setPreserveRatio(true);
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
            hideFeedback();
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
            showFeedback(result.message(), true);
            return;
        }
        showFeedback(result.message(), false);
        if (onAvatarSaved != null) {
            onAvatarSaved.run();
        }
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

    private void showFeedback(String message, boolean error) {
        feedbackLabel.setText(message == null ? "" : message);
        feedbackLabel.setStyle(error ? "-fx-text-fill: #d32f2f;" : "-fx-text-fill: #2e7d32;");
        feedbackLabel.setVisible(true);
        feedbackLabel.setManaged(true);
    }

    private void hideFeedback() {
        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false);
    }
}
