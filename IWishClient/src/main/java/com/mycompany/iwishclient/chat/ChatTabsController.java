/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;

import javafx.scene.control.Button;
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
    private StackPane tabContent;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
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
