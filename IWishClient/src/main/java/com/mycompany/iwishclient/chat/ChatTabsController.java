/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.mycompany.iwishclient.friend.FriendEvents;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class ChatTabsController implements Initializable {

    @FXML
    private Button friendsTab;
    @FXML
    private Button giftsTab;
    @FXML
    private Label giftsBadge;
    @FXML
    private StackPane tabContent;

    private final GiftChatService giftChatService = new GiftChatService();
    private final ChangeListener<String> onGiftMessage = (obs, old, value) -> updateGiftsBadge();
    private final ChangeListener<Number> onBadgeRefresh = (obs, old, value) -> updateGiftsBadge();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        FriendEvents.GIFT_MESSAGE.addListener(new WeakChangeListener<>(onGiftMessage));
        FriendEvents.READS.addListener(new WeakChangeListener<>(onBadgeRefresh));
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onBadgeRefresh));
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onBadgeRefresh));
        updateGiftsBadge();
    }

    private void updateGiftsBadge() {
        int count = giftChatService.unreadTotal();
        giftsBadge.setText(count > 99 ? "99+" : String.valueOf(count));
        giftsBadge.setVisible(count > 0);
        giftsBadge.setManaged(count > 0);
    }

    @FXML
    public void showFriends() {
        select(friendsTab, giftsTab, "chat.fxml");
    }

    @FXML
    public void showGifts() {
        select(giftsTab, friendsTab, "gift-chat.fxml");
    }

    private void select(Button selected, Button other, String screen) {
        selected.getStyleClass().setAll("button", "tab-selected");
        other.getStyleClass().setAll("button", "tab");
        try {
            Node content = FXMLLoader.load(getClass().getResource(
                    "/com/mycompany/iwishclient/fxml/features/chat/" + screen));
            tabContent.getChildren().setAll(content);
        } catch (IOException e) {
            throw new IllegalStateException("Could not load " + screen, e);
        }
    }
}
