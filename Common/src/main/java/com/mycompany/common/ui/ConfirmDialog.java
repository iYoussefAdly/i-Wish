package com.mycompany.common.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

/** Confirmation dialog shared by the client and the server. */
public final class ConfirmDialog {

    private ConfirmDialog() {
    }

    /** Returns true only if the user presses the action button. */
    public static boolean show(Window owner, String title, String message, String actionText) {
        return open(owner, title, message, actionText, "confirm-action", true);
    }

    /** Message with a single OK button, for success and error results. */
    public static void info(Window owner, String title, String message) {
        open(owner, title, message, "OK", "confirm-ok", false);
    }

    private static boolean open(Window owner, String title, String message, String actionText,
            String actionStyle, boolean cancellable) {
        Stage dialog = new Stage(StageStyle.TRANSPARENT);
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);

        Label heading = new Label(title);
        heading.getStyleClass().add("confirm-title");
        heading.setWrapText(true);
        Label body = new Label(message);
        body.getStyleClass().add("confirm-message");
        body.setWrapText(true);

        boolean[] confirmed = {false};
        Button cancel = new Button("Cancel");
        cancel.getStyleClass().add("confirm-cancel");
        cancel.setCancelButton(true);
        cancel.setOnAction(e -> dialog.close());
        Button action = new Button(actionText);
        action.getStyleClass().add(actionStyle);
        action.setDefaultButton(!cancellable);
        action.setOnAction(e -> {
            confirmed[0] = true;
            dialog.close();
        });

        HBox buttons = cancellable ? new HBox(10, cancel, action) : new HBox(action);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        VBox card = new VBox(14, heading, body, buttons);
        card.getStyleClass().add("confirm-card");
        card.setPrefWidth(360);
        card.setMaxWidth(360);

        StackPane root = new StackPane(card);
        root.setStyle("-fx-background-color: transparent; -fx-padding: 32;");
        Scene scene = new Scene(root, Color.TRANSPARENT);
        scene.getStylesheets().add(ConfirmDialog.class.getResource("confirm.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
        return confirmed[0];
    }
}
