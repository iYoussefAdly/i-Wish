/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.notification;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;

import javafx.scene.control.Label;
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
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        service.listNotifications();
        emptyHint.setVisible (false);
        emptyHint.setManaged(false);
        
        list.getChildren().addAll(
            row("🎁", "The desk lamp is fully paid",
                "You, Mona and Youssef covered the whole 600 EGP for Sara.", "2 min ago", true),
            row("👤", "Nour Samir wants to be friends",
                "Open Find friends to accept or decline.", "1 hour ago", true),
            row("🔁", "Your 300 EGP is refunded",
                "Youssef removed the e-book reader from the wish list.", "Yesterday", false),
            row("✅", "Youssef accepted your request",
                "You can now see each other's wish lists.", "12 Dec", false)
        );
    }

    private HBox row(String icon, String title, String body, String time, boolean unread) {
        StackPane iconBox = new StackPane(new Label(icon));
        iconBox.getStyleClass().add("notice-icon");

        VBox text = new VBox(3);
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("body-strong");
        Label bodyLabel = new Label(body);
        bodyLabel.getStyleClass().add("muted");
        bodyLabel.setWrapText(true);
        text.getChildren().addAll(titleLabel, bodyLabel);
        HBox.setHgrow(text, Priority.ALWAYS);

        Label timeLabel = new Label(time);
        timeLabel.getStyleClass().add("muted");
        timeLabel.setMinWidth(Label.USE_PREF_SIZE);

        HBox row = new HBox(14, iconBox, text, timeLabel);
        row.getStyleClass().add(unread ? "notice-unread" : "notice");
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }
    
}
