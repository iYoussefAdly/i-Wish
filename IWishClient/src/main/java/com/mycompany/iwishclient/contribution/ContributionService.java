/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.contribution;

/**
 *
 * @author mbp
 */
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;

public class ContributionService {

    private final Gson gson = new Gson();

    public ContributionResponse contribute(long wishItemId, String amountText) {
        return contribute(wishItemId, amountText, UUID.randomUUID().toString());
    }

    public ContributionResponse contribute(long wishItemId, String amountText, String requestKey) {
        if (Session.getCurrentUser() == null) {
            return ContributionResponse.failure("UNAUTHENTICATED", "Sign in first.");
        }

        JsonObject payload = new JsonObject();
        payload.addProperty("wishItemId", wishItemId);
        payload.addProperty("amount", amountText);
        payload.addProperty("requestKey", requestKey);

        String line = "CONTRIBUTION_ADD|" + Session.getCurrentUser().id() + "|" + gson.toJson(payload);

        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(line);
            String response = connection.readLine();
            if (response == null || response.isBlank()) {
                return ContributionResponse.failure("INTERNAL", "Empty response from server.");
            }
            return parseResponse(response);
        } catch (IOException ex) {
            return ContributionResponse.failure("INTERNAL", "Cannot reach the server.");
        }
    }

    private ContributionResponse parseResponse(String response) {
        try {
            JsonElement parsed = JsonParser.parseString(response);
            if (!parsed.isJsonObject()) {
                return ContributionResponse.failure("INTERNAL", "Invalid server response.");
            }

            JsonObject data = parsed.getAsJsonObject();
            boolean ok = data.has("ok") && data.get("ok").getAsBoolean();
            if (!ok) {
                String code = data.has("errorCode") && !data.get("errorCode").isJsonNull()
                        ? data.get("errorCode").getAsString()
                        : "INTERNAL";
                String message = data.has("message") && !data.get("message").isJsonNull()
                        ? data.get("message").getAsString()
                        : "";
                return ContributionResponse.failure(code, message);
            }

            BigDecimal raised = new BigDecimal(data.get("raised").getAsString());
            BigDecimal remaining = new BigDecimal(data.get("remaining").getAsString());
            boolean completed = data.get("completed").getAsBoolean();
            return ContributionResponse.success(raised, remaining, completed);
        } catch (RuntimeException ex) {
            return ContributionResponse.failure("INTERNAL", "Invalid server response.");
        }
    }
}
