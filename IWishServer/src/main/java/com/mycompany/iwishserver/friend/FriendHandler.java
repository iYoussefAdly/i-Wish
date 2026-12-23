/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.iwishserver.RequestHandler;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 *
 * @author ranamustafa
 */
public class FriendHandler implements RequestHandler {

    private final FriendService service = new FriendService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case FriendActions.FRIEND_LIST:
            case FriendActions.FRIEND_REQUEST_LIST:
            case FriendActions.FRIEND_REQUEST_SEND:
            case FriendActions.FRIEND_REQUEST_RESPOND:
            case FriendActions.FRIEND_REMOVE:
            case FriendActions.FRIEND_SEARCH:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case FriendActions.FRIEND_LIST:
                    return service.listFriends(userId);
                case FriendActions.FRIEND_REQUEST_LIST:
                    return service.listRequests(userId);
                case FriendActions.FRIEND_REQUEST_SEND:
                    return service.sendRequest(userId, read(payload).get("userId").getAsLong());

                case FriendActions.FRIEND_REQUEST_RESPOND: {
                    JsonObject data = read(payload);
                    return service.respondToRequest(data.get("userId").getAsLong(), userId, data.get("accept").getAsBoolean());
                }
                case FriendActions.FRIEND_REMOVE:
                    return service.removeFriend(userId, read(payload).get("userId").getAsLong());
                case FriendActions.FRIEND_SEARCH:
                    return service.searchUsers(userId, read(payload).get("query").getAsString());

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
