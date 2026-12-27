/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.friend.FindFriendsController;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendService;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Text;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class ChatController implements Initializable {

    @FXML
    private TextField friendSearch;
    @FXML
    private ListView<Friend> friendList;
    @FXML
    private Label chatName;
    @FXML
    private Button olderButton;
    @FXML
    private Label emptyHint;
    @FXML
    private ScrollPane scroll;
    @FXML
    private VBox messageBox;
    @FXML
    private HBox composer;
    @FXML
    private TextArea input;
    @FXML
    private Button sendButton;
    @FXML
    private VBox giftPanel;
    @FXML
    private HBox chatHeader;
    @FXML
    private ImageView chatAvatar;

    private final ChatService service = new ChatService();
    private final FriendService friendService = new FriendService();

    private record Friend(long id, String name, int avatarId,
            long lastMessageId, String preview, String sentAt, int unread, boolean online) {

    }

    private final ObservableList<Friend> friends = FXCollections.observableArrayList();
    private final FilteredList<Friend> shownFriends = new FilteredList<>(friends);

    private long friendId;
    private long oldestMessageId;

    private final ChangeListener<String> onMessage = (obs, old, json) -> receive(json);
    private final ChangeListener<Number> onFriendsChanged = (obs, old, value) -> loadFriends();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        growingInput(input, sendButton::fire);
        show(giftPanel, false);      // used later by the secret gift chat
        show(olderButton, false);
        friendList.setItems(shownFriends);
        friendList.setCellFactory(list -> friendCell());
        friendList.setPlaceholder(new Label("No friends found."));
        friendSearch.textProperty().addListener((obs, old, text) -> {
            String wanted = text.trim().toLowerCase();
            shownFriends.setPredicate(friend -> friend.name().toLowerCase().contains(wanted));
        });
        loadFriends();
        FriendEvents.MESSAGE.addListener(new WeakChangeListener<>(onMessage));
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onFriendsChanged));
    }

    private void loadFriends() {
        Map<Long, JsonObject> chats = new HashMap<>();
        for (var item : service.summary()) {
            JsonObject chat = item.getAsJsonObject();
            chats.put(chat.get("friendId").getAsLong(), chat);
            
        }

        List<Friend> loaded = new ArrayList<>();
        String response = friendService.listFriends();
        if (!response.isEmpty()) {
            for (String friend : response.split(",")) {
                String[] parts = friend.split(":");
                long id = Long.parseLong(parts[0]);
                int avatarId = Integer.parseInt(parts[2]);
                JsonObject chat = chats.get(id);
                boolean online = parts.length > 3 && parts[3].equals("1");
                if (chat == null) {
                    loaded.add(new Friend(id, parts[1], avatarId, 0, "", "", 0, online));
                } else {
    boolean mine = chat.get("senderId").getAsLong() == Session.getCurrentUser().id();
    loaded.add(new Friend(id, parts[1], avatarId,
            chat.get("messageId").getAsLong(),
            (mine ? "You: " : "") + chat.get("body").getAsString().replace('\n', ' '),
            chat.get("sentAt").getAsString(),
            chat.get("unread").getAsInt(), online));
}
            }
        }
        loaded.sort(Comparator.comparingLong(Friend::lastMessageId).reversed()
                .thenComparing(Friend::name, String.CASE_INSENSITIVE_ORDER));
        friends.setAll(loaded);

        if (friends.stream().noneMatch(friend -> friend.id() == friendId)) {
            friendId = 0;
            chatName.setText("");
            messageBox.getChildren().clear();
            show(olderButton, false);
            show(composer, false);
            hint(friends.isEmpty() ? "Add a friend to start chatting." : "Choose a friend to start chatting.");
            show(chatHeader, false);
            show(scroll, false);
        }
    }

    private ListCell<Friend> friendCell() {
        return new ListCell<>() {
            {
                setOnMouseClicked(e -> {
                    if (getItem() != null) {
                        open(getItem().id());
                    }
                });
            }

            @Override
            protected void updateItem(Friend friend, boolean empty) {
                super.updateItem(friend, empty);
                setPrefWidth(0);
                if (empty || friend == null) {
                    setGraphic(null);
                    return;
                }
                ImageView avatar = new ImageView(avatarImage(friend.avatarId()));
                avatar.setFitWidth(36);
                avatar.setFitHeight(36);

                Label name = new Label(friend.name());
                name.getStyleClass().add("chat-friend");
                VBox text = new VBox(2, name);
                text.setMinWidth(0);
                HBox.setHgrow(text, Priority.ALWAYS);
                if (!friend.preview().isEmpty()) {
                    Label preview = new Label(friend.preview());
                    preview.getStyleClass().add("chat-preview");
                    text.getChildren().add(preview);
                }

                VBox side = new VBox(4);
                side.setAlignment(Pos.TOP_RIGHT);
                side.setMinWidth(Region.USE_PREF_SIZE);
                if (!friend.sentAt().isEmpty()) {
                    Label time = new Label(shortTime(friend.sentAt()));
                    time.getStyleClass().add("chat-time");
                    side.getChildren().add(time);
                }
                if (friend.unread() > 0) {
                    Label count = new Label(friend.unread() > 99 ? "99+" : String.valueOf(friend.unread()));
                    count.getStyleClass().add("chat-count");
                    side.getChildren().add(count);
                }

                HBox row = new HBox(10, FindFriendsController.withStatus(avatar, friend.online()), text, side);
                row.setAlignment(Pos.CENTER_LEFT);
                if (friend.id() == friendId) {
                    row.getStyleClass().add("chat-row-selected");
                } else if (friend.unread() > 0) {
                    row.getStyleClass().add("chat-row-unread");
                } else {
                    row.getStyleClass().add("chat-row");
                }

                setGraphic(row);
            }
        };
    }

    private Image avatarImage(int avatarId) {
        String path = "/com/mycompany/iwishclient/images/avatars/avatar-"
                + FindFriendsController.AVATARS[avatarId - 1] + ".png";
        return new Image(getClass().getResource(path).toExternalForm());
    }

    private String shortTime(String sentAt) {
       return sentAt.startsWith(LocalDate.now().toString()) ? clock(sentAt) : sentAt.substring(5, 10);
    }

    private void markRead() {
        service.markRead(friendId);
        FriendEvents.READS.set(FriendEvents.READS.get() + 1);
        loadFriends();
    }

    private void open(long id) {
        friendId = id;
        oldestMessageId = 0;
        show(composer, true);
        friends.stream().filter(friend -> friend.id() == id).findFirst()
                .ifPresent(friend -> {
                    chatName.setText(friend.name());
                    chatAvatar.setImage(avatarImage(friend.avatarId()));
                });
        show(chatHeader, true);
        show(scroll, true);
        messageBox.getChildren().clear();
        addOlderPage();
        hint(messageBox.getChildren().isEmpty() ? "No messages yet. Say hello!" : "");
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
        JsonArray page = service.history(friendId, oldestMessageId);
        for (int i = 0; i < page.size(); i++) {
            messageBox.getChildren().add(i, bubble(page.get(i).getAsJsonObject()));
        }
        if (!page.isEmpty()) {
            oldestMessageId = page.get(0).getAsJsonObject().get("messageId").getAsLong();
        }
        show(olderButton, page.size() == ChatService.PAGE_SIZE);
        addDayLabels();
    }

    @FXML
    private void loadOlder(ActionEvent event) {
        addOlderPage();
    }

    @FXML
    private void send(ActionEvent event) {
        String body = input.getText().trim();
        if (body.isEmpty() || friendId == 0) {
            return;
        }
        JsonObject message = service.sendMessage(friendId, body);
        if (message == null) {
            hint("Your message was not sent.");
            return;
        }
        input.clear();
        append(message);
        loadFriends();
    }

    private void receive(String json) {
        if (friendList.getScene() == null) {
            return;
        }
        JsonObject message = JsonParser.parseString(json).getAsJsonObject();
        if (message.get("senderId").getAsLong() == friendId) {
            append(message);
            markRead();
        } else {
            loadFriends();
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

        Label text = new Label(message.get("body").getAsString());
        text.getStyleClass().add("bubble-text");
        text.setWrapText(true);
        String sentAt = message.get("sentAt").getAsString();
       Label time = new Label(sentAt.length() < 16 ? sentAt : clock(sentAt));
        time.getStyleClass().add("bubble-time");

        VBox box = new VBox(4, text, time);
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

    private void show(javafx.scene.Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }

    static void growingInput(TextArea input, Runnable send) {
        input.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ENTER) {
                e.consume();
                if (e.isShiftDown()) {
                    input.replaceSelection("\n");
                } else {
                    send.run();
                }
            }
        });
        Text measure = new Text();
        Runnable resize = () -> {
            measure.setFont(input.getFont());
            measure.setWrappingWidth(Math.max(1, input.getWidth() - 48));
            measure.setText(input.getText() + " ");
            double height = measure.getLayoutBounds().getHeight() + 26;
            input.setPrefHeight(Math.max(46, Math.min(112, height)));
        };
        input.setMinHeight(Region.USE_PREF_SIZE);
        input.setPrefHeight(46);
        input.textProperty().addListener((obs, old, text) -> resize.run());
        input.widthProperty().addListener((obs, old, width) -> resize.run());
    }
    
    static String clock(String sentAt) {
    return java.time.LocalTime.parse(sentAt.substring(11, 16))
            .format(java.time.format.DateTimeFormatter.ofPattern("h:mm a", java.util.Locale.ENGLISH));
}
}
