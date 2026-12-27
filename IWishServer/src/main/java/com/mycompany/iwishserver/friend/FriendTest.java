/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.db.Database;
import com.mycompany.iwishserver.notification.NotificationActions;
import com.mycompany.iwishserver.notification.NotificationHandler;

/**
 *
 * @author ranamustafa
 */
public class FriendTest {

    
    
    
    private static final FriendHandler friends = new FriendHandler();
    private static final NotificationHandler notifications = new NotificationHandler();
    private static int failed = 0;

    public static void main(String[] args) {
        Database.start();

        // start clean: no friendship and no pending request between 1 and 2
        friend(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}");
        friend(2, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":1,\"accept\":false}");
        friend(1, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":2,\"accept\":false}");

        check("send request", friend(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":2}"), "OK");
        check("send again", friend(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":2}"), "ALREADY_EXISTS");
        check("send to myself", friend(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":1}"), "INVALID_INPUT");
        has("2 sees the request", friend(2, FriendActions.FRIEND_REQUEST_LIST, null), "1:");
        has("search shows SENT", friend(1, FriendActions.FRIEND_SEARCH, "{\"query\":\"\"}"), ":SENT");
        has("search shows RECEIVED", friend(2, FriendActions.FRIEND_SEARCH, "{\"query\":\"\"}"), ":RECEIVED");

        JsonObject request = newest(2);
        check("notification type", text(request, "type"), "FRIEND_REQUEST");
        check("notification actor", text(request, "actorId"), "1");
        check("buttons shown", text(request, "canRespond"), "true");

        int before = unread(2);
        long id = request.has("notificationId") ? request.get("notificationId").getAsLong() : 0;
        String payload = "{\"notificationId\":" + id + "}";
        check("mark read", notification(2, NotificationActions.NOTIFICATION_MARK_READ, payload), "OK");
        check("unread goes down", String.valueOf(unread(2)), String.valueOf(before - 1));
        check("mark someone else's", notification(1, NotificationActions.NOTIFICATION_MARK_READ, payload), "NOT_FOUND");

        check("accept", friend(2, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":1,\"accept\":true}"), "OK");
        check("buttons hidden", text(newest(2), "canRespond"), "false");
        check("1 is told", text(newest(1), "type"), "FRIEND_ACCEPTED");
        has("1 has friend 2", friend(1, FriendActions.FRIEND_LIST, null), "2:");

        check("remove", friend(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}"), "OK");
        check("remove again", friend(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}"), "NOT_FOUND");
        check("bad payload", friend(1, FriendActions.FRIEND_REMOVE, "hello"), "INVALID_INPUT");

        System.out.println(failed == 0 ? "ALL PASSED" : failed + " FAILED");
        Database.stop();
    }

    private static String friend(long userId, String action, String payload) {
        return friends.handle(userId, action, payload);
    }

    private static String notification(long userId, String action, String payload) {
        return notifications.handle(userId, action, payload);
    }

    private static int unread(long userId) {
        return Integer.parseInt(notification(userId, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
    }

    /** The newest notification of a user, or an empty object when there is none. */
    private static JsonObject newest(long userId) {
        String json = notification(userId, NotificationActions.NOTIFICATION_LIST, null);
        try {
            JsonArray list = JsonParser.parseString(json).getAsJsonArray();
            return list.isEmpty() ? new JsonObject() : list.get(0).getAsJsonObject();
        } catch (RuntimeException ex) {
            return new JsonObject();
        }
    }

    private static String text(JsonObject item, String key) {
        return item.has(key) ? item.get(key).getAsString() : "(missing " + key + ")";
    }

    private static void check(String name, String actual, String expected) {
        report(name, expected.equals(actual), actual);
    }

    private static void has(String name, String actual, String part) {
        report(name, actual != null && actual.contains(part), actual);
    }

    private static void report(String name, boolean ok, String actual) {
        if (!ok) {
            failed++;
        }
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + (ok ? "" : "   -> got: " + actual));
    }

//    public static void main(String[] args) {
//        Database.start();
//        FriendService service = new FriendService();
////      test send friend request
////      System.out.println(service.sendRequest(1, 2)); 
////      System.out.println(service.sendRequest(2, 1));
//
////      test list friend request 
////      System.out.println("requests of 2: " + service.listRequests(2));
////      System.out.println("requests of 1: " + service.listRequests(1));
////      test respond to friend request
////      System.out.println(service.respondToRequest(2, 1, true));   
////      System.out.println(service.respondToRequest(2, 1, true));   
////      System.out.println("requests of 1: " + service.listRequests(1));
////      test friend lis 
////      System.out.println("friends of 1: " + service.listFriends(1));
////      System.out.println("friends of 2: " + service.listFriends(2));
////      test remove friends
////      System.out.println("friends of 1: " + service.listFriends(1));
////      System.out.println(service.removeFriend(1, 2));
////      System.out.println(service.removeFriend(1, 2));
////      System.out.println("friends of 1: " + service.listFriends(1));
//        FriendHandler handler = new FriendHandler();
//        System.out.println(handler.handle(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":2}"));
//        System.out.println(handler.handle(2, FriendActions.FRIEND_REQUEST_LIST, null));
//        System.out.println(handler.handle(2, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":1,\"accept\":true}"));
//        System.out.println(handler.handle(1, FriendActions.FRIEND_LIST, null));
//        System.out.println(handler.handle(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}"));
//        Database.stop();
//    }
}
