/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.notification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javafx.scene.Node;
import javafx.scene.layout.Region;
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
        list.setMaxWidth(820);
        list.setSpacing(8);
        list.setStyle("-fx-padding: 0 14 12 0;");
        String section = "";
        for (JsonElement element : service.listNotifications()) {
            JsonObject item = element.getAsJsonObject();
            String day = section(createdAt(item));
            if (!day.equals(section)) {
                section = day;
                Label header = new Label(day);
                header.getStyleClass().add("notif-section");
                list.getChildren().add(header);
            }
            list.getChildren().add(row(item));
        }
        boolean empty = list.getChildren().isEmpty();
        emptyHint.setVisible(empty);
        emptyHint.setManaged(empty);
    }

    private HBox row(JsonObject item) {
        String type = item.get("type").getAsString();
        long notificationId = item.get("notificationId").getAsLong();
        long wishItemId = longValue(item, "wishItemId");
        boolean unread = !item.get("isRead").getAsBoolean();

        ImageView picture = new ImageView(new Image(getClass().getResource(
                "/com/mycompany/iwishclient/images/" + icon(type) + ".png").toExternalForm()));
        picture.setFitWidth(20);
        picture.setFitHeight(20);
        picture.setPreserveRatio(true);
        StackPane iconBox = new StackPane(picture);
        iconBox.getStyleClass().addAll("notif-icon", "notif-" + type.toLowerCase(Locale.ROOT).replace('_', '-'));

        Label title = new Label(title(type));
        title.getStyleClass().add("body-strong");
        Region dot = new Region();
        dot.getStyleClass().add("notif-dot");
        dot.setVisible(unread);
        dot.setManaged(unread);
        HBox titleLine = new HBox(8, title, dot);
        titleLine.setAlignment(Pos.CENTER_LEFT);

        Label body = new Label(item.get("body").getAsString());
        body.getStyleClass().add("notif-body");
        body.setWrapText(true);
        VBox text = new VBox(4, titleLine, body);
        HBox.setHgrow(text, Priority.ALWAYS);

        if (item.get("canRespond").getAsBoolean()) {
            long actorId = item.get("actorId").getAsLong();
            Button accept = answerButton("Accept", "button-primary", actorId, true);
            Button decline = answerButton("Decline", "button-secondary", actorId, false);
            accept.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            decline.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            text.getChildren().add(actions(accept, decline));
        }

        if (booleanValue(item, "canCelebrate") && wishItemId > 0) {
            String itemName = stringValue(item, "itemName");
            Button watch = new Button("▶ See what's inside");
            watch.getStyleClass().add("button-primary");
            watch.setOnAction(e -> openCelebration(wishItemId, notificationId, itemName));
            text.getChildren().add(actions(watch));
            for (Node target : new Node[]{text, iconBox}) {
                target.setCursor(Cursor.HAND);
                target.setOnMouseClicked(e -> {
                    e.consume();
                    openCelebration(wishItemId, notificationId, itemName);
                });
            }
        }

        Label time = new Label(time(createdAt(item)));
        time.getStyleClass().add("notif-time");
        time.setMinWidth(Label.USE_PREF_SIZE);

        Button delete = new Button("✕");
        delete.getStyleClass().add("notif-delete");
        delete.setMinWidth(Button.USE_PREF_SIZE);
        delete.setOnAction(e -> {
            service.delete(notificationId);
            FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);
        });

        HBox row = new HBox(14, iconBox, text, time, delete);
        row.getStyleClass().add("notif");
        if (unread) {
            row.getStyleClass().add("notif-new");
            row.setCursor(Cursor.HAND);
            row.setOnMouseClicked(e -> markRead(notificationId));
        }
        delete.visibleProperty().bind(row.hoverProperty().or(delete.focusedProperty()));
        return row;
    }

    private HBox actions(Button... buttons) {
        for (Button button : buttons) {
            button.getStyleClass().add("notif-action");
            button.setMinWidth(Button.USE_PREF_SIZE);
        }
        HBox box = new HBox(8, buttons);
        box.getStyleClass().add("notif-actions");
        return box;
    }

    private static LocalDateTime createdAt(JsonObject item) {
        return LocalDateTime.parse(item.get("createdAt").getAsString().substring(0, 16).replace(' ', 'T'));
    }

    private static String section(LocalDateTime when) {
        LocalDate today = LocalDate.now();
        if (when.toLocalDate().equals(today)) {
            return "Today";
        }
        return when.toLocalDate().equals(today.minusDays(1)) ? "Yesterday" : "Earlier";
    }

    private static String time(LocalDateTime when) {
        boolean recent = !when.toLocalDate().isBefore(LocalDate.now().minusDays(1));
        return when.format(DateTimeFormatter.ofPattern(recent ? "HH:mm" : "d MMM, HH:mm", Locale.ENGLISH));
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
            case "GIFT_FUNDED", "GIFT_CONTRIBUTION" ->
                "icon-heart";
            case "GIFT_RECEIVED" ->
                "wrapped-gift";
            case "GIFT_CONTRIBUTED" ->
                "icon-heart";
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
            case "GIFT_CONTRIBUTION" ->
                "A friend chipped in";
            case "GIFT_RECEIVED" ->
                "Your gift is ready";
            case "GIFT_CONTRIBUTED" ->
                "New contribution";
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
