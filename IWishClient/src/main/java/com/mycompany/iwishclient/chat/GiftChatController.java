package com.mycompany.iwishclient.chat;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.friend.FriendEvents;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;

/**
 *
 * @author youssef adly
 */
public class GiftChatController implements Initializable {

    @FXML
    private TextField giftSearch;
    @FXML
    private ListView<GiftChat> giftList;
    @FXML
    private HBox chatHeader;
    @FXML
    private Label chatTitle;
    @FXML
    private Label chatSubtitle;
    @FXML
    private Button olderButton;
    @FXML
    private ScrollPane scroll;
    @FXML
    private VBox messageBox;
    @FXML
    private Label emptyHint;
    @FXML
    private HBox composer;
    @FXML
    private TextArea input;
    @FXML
    private Button sendButton;

    private final GiftChatService service = new GiftChatService();

    private record GiftChat(long wishItemId, String itemName, String ownerName,
            long lastMessageId, String preview, String sentAt, int unread) {
    }

    private final ObservableList<GiftChat> gifts = FXCollections.observableArrayList();
    private final FilteredList<GiftChat> shownGifts = new FilteredList<>(gifts);

    private long wishItemId;
    private long oldestMessageId;

    private final ChangeListener<String> onGiftMessage = (obs, old, json) -> receive(json);
    private final ChangeListener<Number> onListChanged = (obs, old, value) -> loadGifts();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ChatController.growingInput(input, sendButton::fire);
        show(olderButton, false);
        giftList.setItems(shownGifts);
        giftList.setCellFactory(list -> giftCell());
        giftList.setPlaceholder(new Label("A secret chat opens once you and another friend chip in."));
        giftSearch.textProperty().addListener((obs, old, text) -> {
            String wanted = text.trim().toLowerCase();
            shownGifts.setPredicate(gift -> gift.itemName().toLowerCase().contains(wanted)
                    || gift.ownerName().toLowerCase().contains(wanted));
        });
        loadGifts();
        FriendEvents.GIFT_MESSAGE.addListener(new WeakChangeListener<>(onGiftMessage));
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onListChanged));
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onListChanged));
    }

    private void loadGifts() {
        List<GiftChat> loaded = new ArrayList<>();
        long currentUserId = Session.getCurrentUser().id();

        for (var entry : service.list()) {
            JsonObject item = entry.getAsJsonObject();
            long id = item.get("wishItemId").getAsLong();
            String itemName = item.get("itemName").getAsString();
            String ownerName = item.get("ownerName").getAsString();
            long messageId = item.get("messageId").getAsLong();
            String body = item.get("body").isJsonNull() ? "" : item.get("body").getAsString();
            String sentAt = item.get("sentAt").isJsonNull() ? "" : item.get("sentAt").getAsString();
            boolean mine = item.get("senderId").getAsLong() == currentUserId;
            String preview = body.isEmpty() ? "" : (mine ? "You: " : "") + body;
            int unread = item.get("unread").getAsInt();
            loaded.add(new GiftChat(id, itemName, ownerName, messageId, preview, sentAt, unread));
        }

        gifts.setAll(loaded);

        if (gifts.stream().noneMatch(g -> g.wishItemId() == wishItemId)) {
            wishItemId = 0;
            chatTitle.setText("");
            chatSubtitle.setText("");
            messageBox.getChildren().clear();
            show(olderButton, false);
            show(composer, false);
            show(chatHeader, false);
            show(scroll, false);
            hint(gifts.isEmpty()
                    ? "A secret chat opens once you and another friend chip in."
                    : "Choose a friend's wish item to plan a secret surprise.\nThe person you are buying for can't see it.");
        }
    }

    private ListCell<GiftChat> giftCell() {
        return new ListCell<>() {
            {
                setOnMouseClicked(e -> {
                    if (getItem() != null) {
                        open(getItem().wishItemId());
                    }
                });
            }

            @Override
            protected void updateItem(GiftChat gift, boolean empty) {
                super.updateItem(gift, empty);
                setPrefWidth(0);
                if (empty || gift == null) {
                    setGraphic(null);
                    return;
                }

                Label itemLabel = new Label("🎁 " + gift.itemName());
                itemLabel.getStyleClass().addAll("chat-friend", "gift-chat-item");

                Label ownerLabel = new Label("For " + gift.ownerName());
                ownerLabel.getStyleClass().add("chat-preview");

                VBox text = new VBox(2, itemLabel, ownerLabel);
                text.setMinWidth(0);
                HBox.setHgrow(text, Priority.ALWAYS);
                if (!gift.preview().isEmpty()) {
                    Label preview = new Label(gift.preview());
                    preview.getStyleClass().add("chat-preview");
                    text.getChildren().add(preview);
                }

                VBox side = new VBox(4);
                side.setAlignment(Pos.TOP_RIGHT);
                side.setMinWidth(Region.USE_PREF_SIZE);
                if (!gift.sentAt().isEmpty()) {
                    Label time = new Label(shortTime(gift.sentAt()));
                    time.getStyleClass().add("chat-time");
                    side.getChildren().add(time);
                }
                if (gift.unread() > 0) {
                    Label count = new Label(gift.unread() > 99 ? "99+" : String.valueOf(gift.unread()));
                    count.getStyleClass().add("chat-count");
                    side.getChildren().add(count);
                }

                HBox row = new HBox(10, text, side);
                row.setAlignment(Pos.CENTER_LEFT);
                if (gift.wishItemId() == wishItemId) {
                    row.getStyleClass().add("gift-row-selected");
                } else {
                    row.getStyleClass().add("gift-row");
                }
                setGraphic(row);
            }
        };
    }

    private String shortTime(String sentAt) {
        if (sentAt.length() < 16) {
            return sentAt;
        }
        return sentAt.startsWith(LocalDate.now().toString()) ? ChatController.clock(sentAt) : sentAt.substring(5, 10);
    }

    private void markRead() {
        service.markRead(wishItemId);
        FriendEvents.READS.set(FriendEvents.READS.get() + 1);
        loadGifts();
    }

    private void open(long id) {
        wishItemId = id;
        oldestMessageId = 0;
        show(composer, true);
        gifts.stream().filter(g -> g.wishItemId() == id).findFirst()
                .ifPresent(gift -> {
                    chatTitle.setText(gift.itemName());
                    chatSubtitle.setText("Secret chat for " + gift.ownerName() + "'s gift (hidden from " + gift.ownerName() + ")");
                });
        show(chatHeader, true);
        show(scroll, true);
        messageBox.getChildren().clear();
        addOlderPage();
        hint(messageBox.getChildren().isEmpty() ? "No messages yet. Start planning the surprise!" : "");
        markRead();
        scrollToBottom();
    }

    private void addDayLabels() {
        messageBox.getChildren().removeIf(node -> node.getUserData() == null);
        String previous = "";
        for (int i = 0; i < messageBox.getChildren().size(); i++) {
            String day = (String) messageBox.getChildren().get(i).getUserData();
            if (!day.equals(previous)) {
                Label label = new Label(day.equals(LocalDate.now().toString()) ? "Today" : day);
                label.getStyleClass().add("chat-day");
                HBox line = new HBox(label);
                line.setAlignment(Pos.CENTER);
                messageBox.getChildren().add(i++, line);
                previous = day;
            }
        }
    }

    private void addOlderPage() {
        JsonArray page = service.history(wishItemId, oldestMessageId);
        for (int i = 0; i < page.size(); i++) {
            messageBox.getChildren().add(i, bubble(page.get(i).getAsJsonObject()));
        }
        if (!page.isEmpty()) {
            oldestMessageId = page.get(0).getAsJsonObject().get("messageId").getAsLong();
        }
        show(olderButton, page.size() == GiftChatService.PAGE_SIZE);
        addDayLabels();
    }

    @FXML
    private void loadOlder(ActionEvent event) {
        addOlderPage();
    }

    @FXML
    private void send(ActionEvent event) {
        String body = input.getText().trim();
        if (body.isEmpty() || wishItemId == 0) {
            return;
        }
        JsonObject message = service.sendMessage(wishItemId, body);
        if (message == null) {
            hint("Your message was not sent.");
            return;
        }
        input.clear();
        append(message);
        loadGifts();
    }

    private void receive(String json) {
        if (giftList.getScene() == null || json == null || json.isEmpty()) {
            return;
        }
        JsonObject message = JsonParser.parseString(json).getAsJsonObject();
        if (message.get("wishItemId").getAsLong() == wishItemId) {
            append(message);
            markRead();
        } else {
            loadGifts();
        }
    }

    private void append(JsonObject message) {
        hint("");
        messageBox.getChildren().add(bubble(message));
        scrollToBottom();
        addDayLabels();
    }

    private HBox bubble(JsonObject message) {
        boolean mine = message.get("senderId").getAsLong() == Session.getCurrentUser().id();

        VBox box = new VBox(4);
        if (!mine && message.has("senderName") && !message.get("senderName").isJsonNull()) {
            Label author = new Label(message.get("senderName").getAsString());
            author.getStyleClass().add("bubble-author");
            box.getChildren().add(author);
        }

        Label text = new Label(message.get("body").getAsString());
        text.getStyleClass().add("bubble-text");
        text.setWrapText(true);

        String sentAt = message.get("sentAt").getAsString();
        Label time = new Label(sentAt.length() < 16 ? sentAt : ChatController.clock(sentAt));
        time.getStyleClass().add("bubble-time");

        box.getChildren().addAll(text, time);
        box.getStyleClass().add("bubble");
        if (mine) {
            box.getStyleClass().add("bubble-mine");
        }
        box.setMaxWidth(420);
        box.setMinHeight(Region.USE_PREF_SIZE);

        HBox row = new HBox(box);
        row.setUserData(sentAt.substring(0, Math.min(10, sentAt.length())));
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);
        row.setMinHeight(Region.USE_PREF_SIZE);
        return row;
    }

    private void scrollToBottom() {
        Platform.runLater(() -> {
            scroll.applyCss();
            scroll.layout();
            scroll.setVvalue(1);
        });
    }

    private void hint(String text) {
        emptyHint.setText(text);
        show(emptyHint, !text.isEmpty());
    }

    private void show(Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }
}
