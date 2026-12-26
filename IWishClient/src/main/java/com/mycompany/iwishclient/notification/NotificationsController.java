/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.notification;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendService;
import com.mycompany.iwishclient.navigation.SceneManager;
import java.io.IOException;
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

        long notificationId = item.get("notificationId").getAsLong();
        boolean canCelebrate = booleanValue(item, "canCelebrate");
        long wishItemId = longValue(item, "wishItemId");

        if (item.get("canRespond").getAsBoolean()) {
            long actorId = item.get("actorId").getAsLong();
            Button accept = answerButton("Accept", "button-primary", actorId, true);
            Button decline = answerButton("Decline", "button-secondary", actorId, false);
            accept.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            decline.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            row.getChildren().addAll(accept, decline);
        }

        if (canCelebrate && wishItemId > 0) {
            String itemName = stringValue(item, "itemName");
            Button watch = new Button("▶ See what's inside");
            watch.getStyleClass().add("button-primary");
            watch.setMinWidth(Button.USE_PREF_SIZE);
            watch.setOnAction(e -> openCelebration(wishItemId, notificationId, itemName));
            row.getChildren().add(watch);

            text.setCursor(Cursor.HAND);
            text.setOnMouseClicked(e -> {
                e.consume();
                openCelebration(wishItemId, notificationId, itemName);
            });
            iconBox.setCursor(Cursor.HAND);
            iconBox.setOnMouseClicked(e -> {
                e.consume();
                openCelebration(wishItemId, notificationId, itemName);
            });
        }

        String createdAt = item.get("createdAt").getAsString();
        Label time = new Label(createdAt.substring(0, Math.min(16, createdAt.length())));
        time.getStyleClass().add("muted");
        time.setMinWidth(Label.USE_PREF_SIZE);
        row.getChildren().add(time);
        long deleteId = notificationId;
        Button delete = new Button("✕");
        delete.getStyleClass().add("button-danger");
        delete.setMinWidth(Button.USE_PREF_SIZE);
        delete.setOnAction(e -> {
            service.delete(deleteId);
            FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);
        });
        row.getChildren().add(delete);

        boolean unread = !item.get("isRead").getAsBoolean();
        row.getStyleClass().add(unread ? "notice-unread" : "notice");
        row.setAlignment(Pos.CENTER_LEFT);
        if (unread) {
            row.setCursor(Cursor.HAND);
            row.setOnMouseClicked(e -> markRead(notificationId));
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
            case "GIFT_FUNDED" ->
                "icon-heart";
            case "GIFT_RECEIVED" ->
                "wrapped-gift";
            case "CONTRIBUTION_REFUNDED" ->
                "icon-retry";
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
            case "GIFT_FUNDED" ->
                "Gift fully funded";
            case "GIFT_RECEIVED" ->
                "Your gift is ready";
            case "CONTRIBUTION_REFUNDED" ->
                "Contribution refunded";
            default ->
                "Wish list update";
        };
    }

    private void markRead(long id) {
        service.markRead(id);
        FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);   // reloads the list and the bell
    }

    private void openCelebration(long wishItemId, long notificationId, String itemName) {
        markRead(notificationId);
        try {
            SceneManager.showCelebrationVideo(wishItemId, itemName);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not load the celebration video screen", ex);
        }
    }

    private static boolean booleanValue(JsonObject item, String key) {
        JsonElement value = item.get(key);
        return value != null && !value.isJsonNull() && value.getAsBoolean();
    }

    private static long longValue(JsonObject item, String key) {
        JsonElement value = item.get(key);
        return value == null || value.isJsonNull() ? 0L : value.getAsLong();
    }

    private static String stringValue(JsonObject item, String key) {
        JsonElement value = item.get(key);
        return value == null || value.isJsonNull() ? null : value.getAsString();
    }
}
