package com.mycompany.iwishserver.profile;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mycompany.iwishserver.RequestHandler;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ProfileHandler implements RequestHandler {

    private final ProfileService service = new ProfileService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        return ProfileActions.PROFILE_GET.equals(action)
                || ProfileActions.PROFILE_UPDATE_AVATAR.equals(action)
                || ProfileActions.PROFILE_UPDATE_BIRTHDATE.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (ProfileActions.PROFILE_GET.equals(action)) {
            return handleGetProfile(userId);
        }
        if (ProfileActions.PROFILE_UPDATE_AVATAR.equals(action)) {
            return handleUpdateAvatar(userId, payload);
        }
        if (ProfileActions.PROFILE_UPDATE_BIRTHDATE.equals(action)) {
            return handleUpdateBirthdate(userId, payload);
        }
        return "UNKNOWN_ACTION:" + action;
    }

    private String handleGetProfile(long userId) {
        ProfileService.ProfileInfoResult result = service.getProfile(userId);
        if (!result.ok()) {
            return errorJson(result.errorCode(), result.message());
        }
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("displayName", result.displayName());
        out.addProperty("email", result.email());
        if (result.birthdate() != null) {
            out.addProperty("birthdate", result.birthdate());
        } else {
            out.add("birthdate", null);
        }
        return gson.toJson(out);
    }

    private String handleUpdateAvatar(long userId, String payload) {
        JsonObject data = parseJsonObject(payload);
        if (data == null) {
            return errorJson("VALIDATION", "Payload must be a JSON object.");
        }

        String avatar = readString(data, "avatar");
        ProfileService.ProfileResult result = service.updateAvatar(userId, avatar);
        if (!result.ok()) {
            return errorJson(result.errorCode(), result.message());
        }
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("avatarId", result.avatarId());
        out.addProperty("avatarName", result.avatarName());
        out.addProperty("avatarImage", result.avatarImage());
        return gson.toJson(out);
    }

    private String handleUpdateBirthdate(long userId, String payload) {
        JsonObject data = parseJsonObject(payload);
        if (data == null) {
            return errorJson("VALIDATION", "Payload must be a JSON object.");
        }
        String rawBirthdate = readString(data, "birthdate");
        LocalDate birthdate = null;
        if (rawBirthdate != null && !rawBirthdate.isBlank()) {
            try {
                birthdate = LocalDate.parse(rawBirthdate.trim());
            } catch (DateTimeParseException ex) {
                return errorJson("VALIDATION", "Date of birth must be in YYYY-MM-DD format.");
            }
        }
        ProfileService.BirthdateUpdateResult result = service.updateBirthdate(userId, birthdate);
        if (!result.ok()) {
            return errorJson(result.errorCode(), result.message());
        }
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("birthdate", result.birthdate());
        return gson.toJson(out);
    }

    private static JsonObject parseJsonObject(String payload) {
        try {
            JsonElement parsed = JsonParser.parseString(payload == null ? "" : payload);
            return parsed.isJsonObject() ? parsed.getAsJsonObject() : null;
        } catch (RuntimeException ex) {
            return null;
        }
    }

    private static String readString(JsonObject data, String field) {
        JsonElement element = data.get(field);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return null;
        }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            return null;
        }
        return primitive.getAsString();
    }

    private String errorJson(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode);
        out.addProperty("message", message == null ? "" : message);
        return gson.toJson(out);
    }
}
