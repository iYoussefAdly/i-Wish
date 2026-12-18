/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class ChatController implements Initializable {

    @FXML
    private HBox tabs;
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
    private TextField input;
    @FXML
    private Button sendButton;
    @FXML
    private VBox giftPanel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void loadOlder(ActionEvent event) {
    }

    @FXML
    private void send(ActionEvent event) {
    }
    
}
