package com.mycompany.iwishserver.profile;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mycompany.iwishserver.RequestHandler;

public class ProfileHandler implements RequestHandler {

    private final ProfileService service = new ProfileService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        return ProfileActions.PROFILE_UPDATE_AVATAR.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (!ProfileActions.PROFILE_UPDATE_AVATAR.equals(action)) {
            return "UNKNOWN_ACTION:" + action;
        }
        JsonObject data;
        try {
            JsonElement parsed = JsonParser.parseString(payload == null ? "" : payload);
            if (!parsed.isJsonObject()) {
                return errorJson("VALIDATION", "Payload must be a JSON object.");
            }
            data = parsed.getAsJsonObject();
        } catch (RuntimeException ex) {
            return errorJson("VALIDATION", "Payload must be valid JSON.");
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
