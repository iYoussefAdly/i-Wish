/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author mbp
 */
public class ContributionHandler implements RequestHandler {

    private final ContributionService service = new ContributionService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        return ContributionActions.CONTRIBUTION_ADD.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (!ContributionActions.CONTRIBUTION_ADD.equals(action)) {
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

        String wishItemIdText = readString(data, "wishItemId");
        long wishItemId;
        try {
            wishItemId = Long.parseLong(wishItemIdText == null ? "" : wishItemIdText.trim());
        } catch (NumberFormatException ex) {
            return errorJson("VALIDATION", "wishItemId must be a positive number.");
        }

        String amountText = readString(data, "amount");
        String requestKeyText = readString(data, "requestKey");

        ContributionResult result = service.contribute(userId, wishItemId, amountText, requestKeyText);
        if (result.ok()) {
            return successJson(result);
        }
        return errorJson(result.errorCode(), result.message());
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

    private String successJson(ContributionResult result) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("raised", result.raised().toPlainString());
        out.addProperty("remaining", result.remaining().toPlainString());
        out.addProperty("completed", result.completed());
        return gson.toJson(out);
    }

    private String errorJson(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode);
        out.addProperty("message", message == null ? "" : message);
        return gson.toJson(out);
    }
}