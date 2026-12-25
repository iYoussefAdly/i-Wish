/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.notification;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendService;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class NotificationsController implements Initializable {

    @FXML
    private Label emptyHint;
    @FXML
    private VBox list;

    private final NotificationService service = new NotificationService();
    private final FriendService friendService = new FriendService();
    private final ChangeListener<Number> onChange = (obs, old, value) -> load();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        load();
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onChange));
    }

    private void load() {
        list.getChildren().clear();
        for (JsonElement element : service.listNotifications()) {
            list.getChildren().add(row(element.getAsJsonObject()));
        }
        boolean empty = list.getChildren().isEmpty();
        emptyHint.setVisible(empty);
        emptyHint.setManaged(empty);
    }

    private HBox row(JsonObject item) {
        String type = item.get("type").getAsString();

        ImageView picture = new ImageView(new Image(getClass().getResource(
                "/com/mycompany/iwishclient/images/" + icon(type) + ".png").toExternalForm()));
        picture.setFitWidth(20);
        picture.setFitHeight(20);
        picture.setPreserveRatio(true);
        StackPane iconBox = new StackPane(picture);
        iconBox.getStyleClass().add("notice-icon");

        Label title = new Label(title(type));
        title.getStyleClass().add("body-strong");
        Label body = new Label(item.get("body").getAsString());
        body.getStyleClass().add("muted");
        body.setWrapText(true);
        VBox text = new VBox(3, title, body);
        HBox.setHgrow(text, Priority.ALWAYS);

        HBox row = new HBox(14, iconBox, text);

        if (item.get("canRespond").getAsBoolean()) {
            long actorId = item.get("actorId").getAsLong();
            long notificationId = item.get("notificationId").getAsLong();
            Button accept = answerButton("Accept", "button-primary", actorId, true);
            Button decline = answerButton("Decline", "button-secondary", actorId, false);
            accept.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            decline.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            row.getChildren().addAll(accept, decline);
        }

        String createdAt = item.get("createdAt").getAsString();
        Label time = new Label(createdAt.substring(0, Math.min(16, createdAt.length())));
        time.getStyleClass().add("muted");
        time.setMinWidth(Label.USE_PREF_SIZE);
        row.getChildren().add(time);
        long deleteId = item.get("notificationId").getAsLong();
        Button delete = new Button("✕");
        delete.getStyleClass().add("button-danger");
        delete.setMinWidth(Button.USE_PREF_SIZE);
        delete.setOnAction(e -> {
            service.delete(deleteId);
            FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);
        });
        row.getChildren().add(delete);

        row.getStyleClass().add(item.get("isRead").getAsBoolean() ? "notice" : "notice-unread");
        row.setAlignment(Pos.CENTER_LEFT);
        if (!item.get("isRead").getAsBoolean()) {
            long id = item.get("notificationId").getAsLong();
            row.setCursor(Cursor.HAND);
            row.setOnMouseClicked(e -> markRead(id));
        }
        return row;
    }

    private Button answerButton(String text, String style, long actorId, boolean accept) {
        Button button = new Button(text);
        button.getStyleClass().add(style);
        button.setMinWidth(Button.USE_PREF_SIZE);
        button.setOnAction(e -> {
            friendService.respondToRequest(actorId, accept);
            load();
        });
        return button;
    }

    private String icon(String type) {
        return switch (type) {
            case "FRIEND_REQUEST" ->
                "icon-user-plus";
            case "FRIEND_ACCEPTED" ->
                "icon-check";
            default ->
                "wrapped-gift";
        };
    }

    private String title(String type) {
        return switch (type) {
            case "FRIEND_REQUEST" ->
                "Friend request";
            case "FRIEND_ACCEPTED" ->
                "Request accepted";
            default ->
                "Wish list update";
        };
    }

    private void markRead(long id) {
        service.markRead(id);
        FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);   // reloads the list and the bell
    }
}
