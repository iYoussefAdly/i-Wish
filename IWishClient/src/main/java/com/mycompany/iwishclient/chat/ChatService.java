/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author ranamustafa
 */
public class ChatService {

    public static final int PAGE_SIZE = 30;

    public JsonArray history(long friendId, long beforeMessageId) {
        JsonObject data = new JsonObject();
        data.addProperty("friendId", friendId);
        data.addProperty("beforeMessageId", beforeMessageId);
        data.addProperty("limit", PAGE_SIZE);
        String response = send("CHAT_HISTORY", data.toString());
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public JsonObject sendMessage(long friendId, String body) {
        JsonObject data = new JsonObject();
        data.addProperty("recipientId", friendId);
        data.addProperty("body", body);
        String response = send("CHAT_SEND", data.toString());
        return response.startsWith("{") ? JsonParser.parseString(response).getAsJsonObject() : null;
    }

    public JsonArray summary() {
        String response = send("CHAT_SUMMARY", "");
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public int unreadTotal() {
        int total = 0;
        for (var item : summary()) {
            total += item.getAsJsonObject().get("unread").getAsInt();
        }
        return total;
    }

    public void markRead(long friendId) {
        send("CHAT_MARK_READ", "{\"friendId\":" + friendId + "}");
    }

    private String send(String action, String payload) {
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(action + "|" + Session.getCurrentUser().id() + "|" + payload);
            String response = connection.readLine();
            return response == null ? "" : response;
        } catch (IOException e) {
            System.out.println("Cannot reach the server: " + e.getMessage());
            return "";
        }
    }
}
