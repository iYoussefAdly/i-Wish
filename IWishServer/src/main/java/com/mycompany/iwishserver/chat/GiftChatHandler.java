/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.chat;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.OnlineClients;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author ranamustafa
 */
public class GiftChatHandler implements RequestHandler {

    private static final String LIST = "GIFT_LIST";
    private static final String SEND = "GIFT_SEND";
    private static final String HISTORY = "GIFT_HISTORY";
    private static final String MARK_READ = "GIFT_MARK_READ";
    private static final String MESSAGE = "GIFT_MESSAGE";

    private final GiftChatService service = new GiftChatService();

    @Override
    public boolean supports(String action) {
        return LIST.equals(action) || SEND.equals(action)
                || HISTORY.equals(action) || MARK_READ.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            if (LIST.equals(action)) {
                return service.list(userId);
            }
            JsonObject data = JsonParser.parseString(payload).getAsJsonObject();
            long wishItemId = data.get("wishItemId").getAsLong();
            switch (action) {
                case SEND: {
                    String result = service.send(userId, wishItemId, data.get("body").getAsString());
                    if (result.startsWith("{")) {
                        for (long memberId : service.members(wishItemId)) {
                            if (memberId != userId) {
                                OnlineClients.sendToUser(memberId, MESSAGE + "|" + result);
                            }
                        }
                    }
                    return result;
                }
                case HISTORY: {
                    long before = data.has("beforeMessageId") ? data.get("beforeMessageId").getAsLong() : 0;
                    int limit = data.has("limit") ? data.get("limit").getAsInt() : 50;
                    return service.history(userId, wishItemId, before, limit);
                }
                case MARK_READ:
                    return service.markRead(userId, wishItemId);
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }
    }
}
