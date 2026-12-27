/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author ranamustafa
 */
public class FriendService {

    public String listFriends() {
        return list("FRIEND_LIST", "");
    }

    public String listRequests() {
        return list("FRIEND_REQUEST_LIST", "");
    }

    public void sendRequest(long toId) {
        send("FRIEND_REQUEST_SEND", "{\"userId\":" + toId + "}");
    }

    public void respondToRequest(long requesterId, boolean accept) {
        send("FRIEND_REQUEST_RESPOND", "{\"userId\":" + requesterId + ",\"accept\":" + accept + "}");
    }

    public void removeFriend(long friendId) {
        send("FRIEND_REMOVE", "{\"userId\":" + friendId + "}");
    }

    public String userSearch(String query) {
        String safe = query.replace("\\", "\\\\").replace("\"", "\\\"");
        return list("FRIEND_SEARCH", "{\"query\":\"" + safe + "\"}");
    }

    private String list(String action, String payload) {
        String response = send(action, payload);
        return response.matches("\\d+:.*") ? response : "";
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
}
