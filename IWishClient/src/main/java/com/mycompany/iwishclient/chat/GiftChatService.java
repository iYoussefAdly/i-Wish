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
 * @author youssef adly
 */
public class GiftChatService {

    public static final int PAGE_SIZE = 30;

    public JsonArray list() {
        String response = send("GIFT_LIST", "");
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public JsonArray history(long wishItemId, long beforeMessageId) {
        JsonObject data = new JsonObject();
        data.addProperty("wishItemId", wishItemId);
        data.addProperty("beforeMessageId", beforeMessageId);
        data.addProperty("limit", PAGE_SIZE);
        String response = send("GIFT_HISTORY", data.toString());
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public JsonObject sendMessage(long wishItemId, String body) {
        JsonObject data = new JsonObject();
        data.addProperty("wishItemId", wishItemId);
        data.addProperty("body", body);
        String response = send("GIFT_SEND", data.toString());
        return response.startsWith("{")
                ? JsonParser.parseString(response).getAsJsonObject()
                : null;
    }

    public void markRead(long wishItemId) {
        send("GIFT_MARK_READ", "{\"wishItemId\":" + wishItemId + "}");
    }

    public int unreadTotal() {
        int total = 0;
        for (var item : list()) {
            total += item.getAsJsonObject().get("unread").getAsInt();
        }
        return total;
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
