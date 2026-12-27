package com.mycompany.iwishclient.celebration;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Loads the owner-only celebration details for a fully funded wish item. */
public class CelebrationService {

    public record CelebrationDetails(boolean ok, String errorCode, String message,
            String itemName, List<String> givers) {

        public static CelebrationDetails success(String itemName, List<String> givers) {
            return new CelebrationDetails(true, null, null,
                    itemName == null ? "" : itemName, givers == null ? List.of() : givers);
        }

        public static CelebrationDetails failure(String errorCode, String message) {
            return new CelebrationDetails(false, errorCode, message, "", List.of());
        }
    }

    public CelebrationDetails load(long wishItemId) {
        User user = Session.getCurrentUser();
        if (user == null) {
            return CelebrationDetails.failure("UNAUTHENTICATED", "Sign in first.");
        }
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine("WISH_CELEBRATION_GET|" + user.id() + "|" + wishItemId);
            String response = connection.readLine();
            if (response == null || response.isBlank()) {
                return CelebrationDetails.failure("INTERNAL", "Empty response from server.");
            }
            return parseResponse(response);
        } catch (IOException ex) {
            return CelebrationDetails.failure("INTERNAL", "Cannot reach the server.");
        }
    }

    private CelebrationDetails parseResponse(String response) {
        try {
            JsonElement parsed = JsonParser.parseString(response);
            if (!parsed.isJsonObject()) {
                return CelebrationDetails.failure("INTERNAL", "Invalid server response.");
            }
            JsonObject data = parsed.getAsJsonObject();
            boolean ok = data.has("ok") && !data.get("ok").isJsonNull() && data.get("ok").getAsBoolean();
            if (!ok) {
                String code = data.has("errorCode") && !data.get("errorCode").isJsonNull()
                        ? data.get("errorCode").getAsString() : "INTERNAL";
                String message = data.has("message") && !data.get("message").isJsonNull()
                        ? data.get("message").getAsString() : "";
                return CelebrationDetails.failure(code, message);
            }
            String itemName = data.has("itemName") && !data.get("itemName").isJsonNull()
                    ? data.get("itemName").getAsString() : "";
            List<String> givers = new ArrayList<>();
            if (data.has("givers") && data.get("givers").isJsonArray()) {
                JsonArray array = data.getAsJsonArray("givers");
                for (JsonElement element : array) {
                    if (element != null && !element.isJsonNull()) {
                        givers.add(element.getAsString());
                    }
                }
            }
            return CelebrationDetails.success(itemName, givers);
        } catch (RuntimeException ex) {
            return CelebrationDetails.failure("INTERNAL", "Invalid server response.");
        }
    }
}
