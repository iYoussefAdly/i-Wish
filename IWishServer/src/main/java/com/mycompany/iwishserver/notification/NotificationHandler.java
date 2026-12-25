/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

import com.google.gson.JsonParser;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author ranamustafa
 */
public class NotificationHandler implements RequestHandler {

    public final NotificationService service = new NotificationService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case NotificationActions.NOTIFICATION_LIST:
            case NotificationActions.NOTIFICATION_MARK_READ:
            case NotificationActions.NOTIFICATION_UNREAD_COUNT:
            case NotificationActions.NOTIFICATION_DELETE:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case NotificationActions.NOTIFICATION_LIST:
                    return service.listNotifications(userId);
                case NotificationActions.NOTIFICATION_MARK_READ: {
                    long notificationId = JsonParser.parseString(payload).getAsJsonObject().get("notificationId").getAsLong();
                    return service.markRead(userId, notificationId);
                }
                case NotificationActions.NOTIFICATION_UNREAD_COUNT:
                    return String.valueOf(service.countUnreadNotifications(userId));
                case NotificationActions.NOTIFICATION_DELETE: {
                    long notificationId = JsonParser.parseString(payload).getAsJsonObject().get("notificationId").getAsLong();
                    return service.delete(userId, notificationId);
                }
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }
    }

}
