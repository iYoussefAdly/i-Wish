/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.iwishserver.RequestHandler;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.Notifier;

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
                case FriendActions.FRIEND_REQUEST_SEND: {
                    long other = read(payload).get("userId").getAsLong();
                    return announce(service.sendRequest(userId, other), userId, other);
                }
                case FriendActions.FRIEND_REQUEST_RESPOND: {
                    JsonObject data = read(payload);
                    long other = data.get("userId").getAsLong();
                    return announce(service.respondToRequest(other, userId, data.get("accept").getAsBoolean()), userId, other);
                }
                case FriendActions.FRIEND_REMOVE: {
                    long other = read(payload).get("userId").getAsLong();
                    String result = announce(service.removeFriend(userId, other), userId, other);
                    if ("OK".equals(result)) {
                        Notifier.broadcast("WISHLIST_CHANGED");
                    }
                    return result;
                }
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

    private String announce(String result, long me, long other) {
        if ("OK".equals(result)) {
            Notifier.push(me, "FRIENDS_CHANGED");
            Notifier.push(other, "FRIENDS_CHANGED");
        }
        return result;

    }

}
