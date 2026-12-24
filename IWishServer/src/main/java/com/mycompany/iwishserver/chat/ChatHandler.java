package com.mycompany.iwishserver.chat;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.OnlineClients;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author youssef adly
 */
public class ChatHandler implements RequestHandler {

    private final ChatService service = new ChatService();

    @Override
    public boolean supports(String action) {
        return ChatActions.CHAT_SUMMARY.equals(action)
                || ChatActions.CHAT_MARK_READ.equals(action)
                || ChatActions.CHAT_SEND.equals(action)
                || ChatActions.CHAT_HISTORY.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case ChatActions.CHAT_SUMMARY:
                    return service.getSummary(userId);
                case ChatActions.CHAT_MARK_READ:
                    return service.markRead(userId, read(payload).get("friendId").getAsLong());
                case ChatActions.CHAT_SEND: {
                    JsonObject data = read(payload);
                    long recipientId = data.get("recipientId").getAsLong();
                    String body = data.get("body").getAsString();
                    String result = service.sendDirectMessage(userId, recipientId, body);
                    if (result.startsWith("{")) {
                        OnlineClients.sendToUser(recipientId, ChatActions.CHAT_MESSAGE + "|" + result);
                    }
                    return result;
                }
                case ChatActions.CHAT_HISTORY: {
                    JsonObject data = read(payload);
                    long friendId = data.get("friendId").getAsLong();
                    long beforeMessageId = data.has("beforeMessageId") && !data.get("beforeMessageId").isJsonNull()
                            ? data.get("beforeMessageId").getAsLong()
                            : 0L;
                    int limit = data.has("limit") && !data.get("limit").isJsonNull()
                            ? data.get("limit").getAsInt()
                            : 50;
                    return service.getDirectHistory(userId, friendId, beforeMessageId, limit);
                }
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }
    }

    private JsonObject read(String payload) {
        return JsonParser.parseString(payload).getAsJsonObject();
    }
}
