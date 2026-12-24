/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.notification;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author ranamustafa
 */
public class NotificationService {

    public JsonArray listNotifications() {
        String response = send("NOTIFICATION_LIST", "");
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public void markRead(long notificationId) {
        send("NOTIFICATION_MARK_READ", "{\"notificationId\":" + notificationId + "}");
    }

    public int countUnreadNotifications() {
        String response = send("NOTIFICATION_UNREAD_COUNT", "");
        return response.matches("\\d+") ? Integer.parseInt(response) : 0;
    }

    private String send(String action, String payload) {
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(action + "|" + Session.getCurrentUser().id() + "|" + payload);
            String response = connection.readLine();
            System.out.println(action + " -> " + response);
            return response == null ? "" : response;
        } catch (IOException e) {
            System.out.println("Cannot reach the server: " + e.getMessage());
            return "";
        }
    }

    public void delete(long notificationId) {
        send("NOTIFICATION_DELETE", "{\"notificationId\":" + notificationId + "}");
    }
}
