/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class FindFriendsController implements Initializable {

    public static final String[] AVATARS = {"gift", "cat", "fox", "panda", "rabbit", "owl", "penguin", "lion"};
    ;

    @FXML
    private Tab friendsTab;
    @FXML
    private Tab requestsTab;
    @FXML
    private TextField friendFilter;
    @FXML
    private TextField searchField;
    @FXML
    private VBox peopleBox;
    @FXML
    private Tab peopleTab;
    @FXML
    private VBox requestBox;
    @FXML
    private VBox friendBox;

    private final FriendService service = new FriendService();
        private final PauseTransition typing = new PauseTransition(Duration.millis(300));

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        showRequests();
        showFriends();
        search(null);
        friendsTab.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                showFriends();
            }
        });
        requestsTab.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                showRequests();
            }
        });
        peopleTab.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                search(null);
            }
        });
        friendFilter.textProperty().addListener((obs, old, text) -> filterFriends(text));
        typing.setOnFinished(e -> search(null));
        searchField.textProperty().addListener((obs, old, text) -> typing.playFromStart());
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onFriendsChanged));
    }

    @FXML
    private void search(ActionEvent event) {

        peopleBox.getChildren().clear();

        String response = service.userSearch(searchField.getText().trim());
        if (response.isEmpty()) {
            peopleBox.getChildren().add(new Label("Nobody found."));
            return;
        }

        for (String person : response.split(",")) {
            String[] parts = person.split(":");
            long id = Long.parseLong(parts[0]);
            Button button = new Button();
            button.getStyleClass().add("button-secondary");

            switch (parts[3]) {
                case "NONE" -> {
                    button.setText("Add friend");
                    button.getStyleClass().setAll("button", "button-primary");
                    button.setOnAction(e -> {
                        service.sendRequest(id);
                        button.setText("pending");
                        button.setDisable(true);
                    });
                }

                case "RECEIVED" -> {
                    button.setText("Accept");
                    button.setOnAction(e -> {
                        service.respondToRequest(id, true);
                        button.setText("Friends");
                        button.setDisable(true);
                    });
                }

                case "SENT" -> {
                    button.setText("Pending");
                    button.setDisable(true);
                }
                default ->
                    showRemove(button, id, parts[1]);

            }
            peopleBox.getChildren().add(personRow(parts[1], Integer.parseInt(parts[2]), button));
        }

    }

    private void showFriends() {
        friendBox.getChildren().clear();
        String response = service.listFriends();
        if (response.isEmpty()) {
            friendBox.getChildren().add(new Label("No friends yet."));
            updateTitles();
            return;
        }

        for (String friend : response.split(",")) {
            String[] parts = friend.split(":");
            long id = Long.parseLong(parts[0]);
            Button remove = new Button("Remove");
            remove.getStyleClass().add("button-danger");
            HBox row = personRow(parts[1], Integer.parseInt(parts[2]), remove);
            row.setId("friend-" + id);
            boolean online = parts.length > 3 && parts[3].equals("1");
            ImageView avatar = (ImageView) row.getChildren().remove(0);
            row.getChildren().add(0, withStatus(avatar, online));
            remove.setOnAction(e -> {
                if (confirmRemove(parts[1])) {
                    removeFriend(id);
                }
            });
            row.setUserData(parts[1].toLowerCase());
            friendBox.getChildren().add(row);
        }
        updateTitles();
        filterFriends(friendFilter.getText());
    }

    private void showRequests() {
        requestBox.getChildren().clear();
        String response = service.listRequests();
        if (!response.isEmpty()) {
            for (String request : response.split(",")) {
                String[] parts = request.split(":");
                long id = Long.parseLong(parts[0]);
                Button accept = new Button("Accept");
                accept.getStyleClass().addAll("button", "button-secondary");
                Button decline = new Button("Decline");
                decline.getStyleClass().addAll("button", "button-secondary");

                HBox row = personRow(parts[1], Integer.parseInt(parts[2]), accept, decline);

                accept.setOnAction(e -> answer(id, row, true));
                decline.setOnAction(e -> answer(id, row, false));

                requestBox.getChildren().add(row);

            }
        }
        updateRequestSection();

    }

    private void answer(long id, HBox row, boolean accept) {
        service.respondToRequest(id, accept);
        requestBox.getChildren().remove(row);
        updateRequestSection();
        if (accept) {
            showFriends();
        }

    }

    private void updateRequestSection() {
        if (requestBox.getChildren().isEmpty()) {
            requestBox.getChildren().add(new Label("No requests right now."));
        }
        updateTitles();
    }

    private void updateTitles() {
        friendsTab.setText(title("Friends", friendBox));
        requestsTab.setText(title("Requests", requestBox));
    }

    private String title(String name, VBox box) {
        long count = box.getChildren().stream().filter(node -> node instanceof HBox).count();
        return count == 0 ? name : name + " (" + count + ")";
    }

    private void filterFriends(String text) {
        String wanted = text.trim().toLowerCase();
        friendBox.getChildren().removeIf(node -> "no-match".equals(node.getId()));
        for (var row : friendBox.getChildren()) {
            boolean match = row.getUserData() == null || row.getUserData().toString().contains(wanted);
            row.setVisible(match);
            row.setManaged(match);
        }
        boolean nothing = friendBox.getChildren().stream().noneMatch(node -> node.isVisible());
        if (nothing && !wanted.isEmpty()) {
            Label none = new Label("No friend matches \"" + text.trim() + "\".");
            none.setId("no-match");
            friendBox.getChildren().add(none);
        }
    }
    public static StackPane withStatus(ImageView avatar, boolean online) {
        Region dot = new Region();
        dot.getStyleClass().addAll("status-dot", online ? "status-online" : "status-offline");
        StackPane stack = new StackPane(avatar, dot);
        stack.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        StackPane.setAlignment(dot, Pos.BOTTOM_RIGHT);
        return stack;
    }

    private HBox personRow(String name, int avatartId, Button... buttons) {
        String path = "/com/mycompany/iwishclient/images/avatars/avatar-" + AVATARS[avatartId - 1] + ".png";
        ImageView avatar = new ImageView(new Image(getClass().getResource(path).toExternalForm()));
        avatar.setFitHeight(40);
        avatar.setFitWidth(40);

        Label nameLabel = new Label(name);
        nameLabel.getStyleClass().add("person-name");
        Region space = new Region();
        HBox.setHgrow(space, Priority.ALWAYS);

        HBox row = new HBox(12, avatar, nameLabel, space);
        row.getChildren().addAll(buttons);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getStyleClass().add("person-card");
        return row;

    }

    private void showRemove(Button button, long id, String name) {
        button.setText("Remove");
        button.getStyleClass().setAll("button", "button-danger");
        button.setOnAction(e -> {
            if (confirmRemove(name)) {
                removeFriend(id);
                showAdd(button, id);
            }
        });
    }

    private void showAdd(Button button, long id) {
        button.setText("Add friend");
        button.getStyleClass().setAll("button", "button-primary");
        button.setOnAction(e -> {
            service.sendRequest(id);
            button.setText("Pending");
            button.setDisable(true);
        });
    }

    private void removeFriend(long id) {
        service.removeFriend(id);
        friendBox.getChildren().removeIf(row -> ("friend-" + id).equals(row.getId()));
        updateTitles();
    }

    private boolean confirmRemove(String name) {
        Stage dialog = new Stage(StageStyle.TRANSPARENT);
        dialog.initOwner(friendBox.getScene().getWindow());
        dialog.initModality(Modality.WINDOW_MODAL);

        Label title = new Label("Remove " + name + "?");
        title.getStyleClass().add("chip-dialog-title");
        Label message = new Label("You will not be friends any more.");
        message.getStyleClass().add("muted-body");

        boolean[] confirmed = {false};
        Button cancel = new Button("Cancel");
        cancel.getStyleClass().add("button-secondary");
        cancel.setCancelButton(true);
        cancel.setOnAction(e -> dialog.close());
        Button remove = new Button("Remove");
        remove.getStyleClass().add("button-accent");
        remove.setOnAction(e -> {
            confirmed[0] = true;
            dialog.close();
        });

        HBox buttons = new HBox(10, cancel, remove);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        VBox card = new VBox(14, title, message, buttons);
        card.getStyleClass().addAll("dialog", "chip-dialog");
        card.setPrefWidth(360);

        StackPane root = new StackPane(card);
        root.setStyle("-fx-background-color: transparent; -fx-padding: 32;");
        Scene scene = new Scene(root, Color.TRANSPARENT);
        scene.getStylesheets().addAll(friendBox.getScene().getStylesheets());
        dialog.setScene(scene);
        dialog.showAndWait();
        return confirmed[0];
    }
    private final ChangeListener<Number> onFriendsChanged = (obs, old, value) -> {
        showFriends();
        showRequests();
        search(null);
    };

}
