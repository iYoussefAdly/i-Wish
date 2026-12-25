/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import javafx.application.Platform;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author ranamustafa
 */
public final class FriendEvents {

    public static final IntegerProperty CHANGES = new SimpleIntegerProperty();
    public static final IntegerProperty CATALOG_CHANGES = new SimpleIntegerProperty();
    public static final IntegerProperty WISHLIST_CHANGES = new SimpleIntegerProperty();
    public static final StringProperty MESSAGE = new SimpleStringProperty();
    public static final IntegerProperty READS = new SimpleIntegerProperty();
    public static final StringProperty GIFT_MESSAGE = new SimpleStringProperty();
    private static ServerConnection connection;

    public static void start() {
        if (connection != null) {
            return;
        }
        try {
            connection = new ServerConnection();
            connection.sendLine("SUBSCRIBE|" + Session.getCurrentUser().id() + "|");
            connection.startListening(line -> {
                if (line.startsWith("CHAT_MESSAGE|")) {
                    String json = line.substring("CHAT_MESSAGE|".length());
                    Platform.runLater(() -> MESSAGE.set(json));
                    return;
                }
                if (line.startsWith("GIFT_MESSAGE|")) {
                    String json = line.substring("GIFT_MESSAGE|".length());
                    Platform.runLater(() -> GIFT_MESSAGE.set(json));
                    return;
                }
                IntegerProperty changed = switch (line) {
                    case "FRIENDS_CHANGED", "NOTIFICATIONS_CHANGED" ->
                        CHANGES;
                    case "CATALOG_CHANGED" ->
                        CATALOG_CHANGES;
                    case "WISHLIST_CHANGED" ->
                        WISHLIST_CHANGES;
                    default ->
                        null;
                };
                if (changed != null) {
                    Platform.runLater(() -> changed.set(changed.get() + 1));
                }
            });
        } catch (IOException e) {
            System.out.println("Cannot listen for updates: " + e.getMessage());
        }
    }

    public static void stop() {
        if (connection == null) {
            return;
        }
        try {
            connection.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        connection = null;
    }
}
