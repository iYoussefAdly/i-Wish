package com.mycompany.iwishclient.account;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

public class AccountService {

    public record AvatarUpdateResult(boolean ok, String message) {
    }

    public AvatarUpdateResult updateAvatar(String avatarName) {
        User user = Session.getCurrentUser();
        ServerConnection connection = Session.getServerConnection();
        if (user == null) {
            return new AvatarUpdateResult(false, "Sign in first.");
        }
        if (connection == null || !connection.isConnected()) {
            return new AvatarUpdateResult(false, "Cannot connect to server. Please try again.");
        }
        JsonObject request = new JsonObject();
        request.addProperty("avatar", avatarName);
        try {
            String response;
            synchronized (connection) {
                connection.sendLine("PROFILE_UPDATE_AVATAR|" + user.id() + "|" + request);
                response = connection.readLine();
            }
            if (response == null) {
                return new AvatarUpdateResult(false, "Server closed the connection. Please try again.");
            }
            JsonObject json;
            try {
                json = JsonParser.parseString(response.trim()).getAsJsonObject();
            } catch (RuntimeException ex) {
                return new AvatarUpdateResult(false, "Server error. Please try again.");
            }
            if (json.has("ok") && !json.get("ok").isJsonNull() && json.get("ok").getAsBoolean()) {
                long avatarId = json.has("avatarId") && !json.get("avatarId").isJsonNull()
                        ? json.get("avatarId").getAsLong() : 0L;
                String name = json.has("avatarName") && !json.get("avatarName").isJsonNull()
                        ? json.get("avatarName").getAsString() : avatarName;
                String image = json.has("avatarImage") && !json.get("avatarImage").isJsonNull()
                        ? json.get("avatarImage").getAsString() : "";
                Session.setCurrentUser(new User(user.id(), user.displayName(),
                        Session.avatarFor(avatarId, name, image)));
                return new AvatarUpdateResult(true, "Avatar updated.");
            }
            String message = json.has("message") && !json.get("message").isJsonNull()
                    ? json.get("message").getAsString() : "Could not update avatar. Please try again.";
            return new AvatarUpdateResult(false, message);
        } catch (IOException ex) {
            return new AvatarUpdateResult(false, "Cannot connect to server. Please try again.");
        }
    }
}
