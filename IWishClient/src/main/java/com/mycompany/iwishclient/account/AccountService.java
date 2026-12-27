package com.mycompany.iwishclient.account;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AccountService {

    public record AvatarUpdateResult(boolean ok, String message) {
    }

    public record ProfileInfoResult(
            boolean ok,
            String message,
            String displayName,
            String email,
            LocalDate birthdate) {
    }

    public record BirthdateUpdateResult(boolean ok, String message, LocalDate birthdate) {
    }

    private record ServerReply(JsonObject json, String errorMessage) {
    }

    public ProfileInfoResult getProfile() {
        User user = Session.getCurrentUser();
        ServerReply reply = sendRequest("PROFILE_GET", user, new JsonObject(), "Could not load profile. Please try again.");
        if (reply.errorMessage() != null) {
            return new ProfileInfoResult(false, reply.errorMessage(), null, null, null);
        }
        JsonObject json = reply.json();
        String displayName = readString(json, "displayName");
        String email = readString(json, "email");
        LocalDate birthdate = parseIsoDate(readString(json, "birthdate"));
        return new ProfileInfoResult(
                true,
                null,
                displayName == null ? user.displayName() : displayName,
                email == null ? "" : email,
                birthdate);
    }

    public AvatarUpdateResult updateAvatar(String avatarName) {
        User user = Session.getCurrentUser();
        JsonObject request = new JsonObject();
        request.addProperty("avatar", avatarName);
        ServerReply reply = sendRequest(
                "PROFILE_UPDATE_AVATAR", user, request, "Could not update avatar. Please try again.");
        if (reply.errorMessage() != null) {
            return new AvatarUpdateResult(false, reply.errorMessage());
        }
        JsonObject json = reply.json();
        long avatarId = json.has("avatarId") && !json.get("avatarId").isJsonNull()
                ? json.get("avatarId").getAsLong() : 0L;
        String name = readString(json, "avatarName");
        String image = readString(json, "avatarImage");
        Session.setCurrentUser(new User(user.id(), user.displayName(),
                Session.avatarFor(avatarId, name != null ? name : avatarName, image != null ? image : "")));
        return new AvatarUpdateResult(true, "Avatar updated.");
    }

    public BirthdateUpdateResult updateBirthdate(LocalDate birthdate) {
        if (birthdate == null || birthdate.isAfter(LocalDate.now())) {
            return new BirthdateUpdateResult(false, "Enter a valid date of birth.", null);
        }
        User user = Session.getCurrentUser();
        JsonObject request = new JsonObject();
        request.addProperty("birthdate", birthdate.toString());
        ServerReply reply = sendRequest(
                "PROFILE_UPDATE_BIRTHDATE", user, request, "Could not update date of birth. Please try again.");
        if (reply.errorMessage() != null) {
            return new BirthdateUpdateResult(false, reply.errorMessage(), null);
        }
        LocalDate updated = parseIsoDate(readString(reply.json(), "birthdate"));
        return new BirthdateUpdateResult(true, "Date of birth updated.", updated != null ? updated : birthdate);
    }

    private ServerReply sendRequest(String action, User user, JsonObject request, String fallbackError) {
        ServerConnection connection = Session.getServerConnection();
        if (user == null) {
            return new ServerReply(null, "Sign in first.");
        }
        if (connection == null || !connection.isConnected()) {
            return new ServerReply(null, "Cannot connect to server. Please try again.");
        }
        try {
            String response;
            synchronized (connection) {
                connection.sendLine(action + "|" + user.id() + "|" + request);
                response = connection.readLine();
            }
            if (response == null) {
                return new ServerReply(null, "Server closed the connection. Please try again.");
            }
            JsonObject json;
            try {
                json = JsonParser.parseString(response.trim()).getAsJsonObject();
            } catch (RuntimeException ex) {
                return new ServerReply(null, "Server error. Please try again.");
            }
            if (json.has("ok") && !json.get("ok").isJsonNull() && json.get("ok").getAsBoolean()) {
                return new ServerReply(json, null);
            }
            String message = readString(json, "message");
            return new ServerReply(null, message != null && !message.isBlank() ? message : fallbackError);
        } catch (IOException ex) {
            return new ServerReply(null, "Cannot connect to server. Please try again.");
        }
    }

    private static String readString(JsonObject json, String field) {
        JsonElement element = json.get(field);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return null;
        }
        return element.getAsString();
    }

    private static LocalDate parseIsoDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException ex) {
            return null;
        }
    }
}
