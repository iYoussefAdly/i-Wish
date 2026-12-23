/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.db.Database;

/**
 *
 * @author ranamustafa
 */
public class NotificationTest {

    public static void main(String[] args) {
        Database.start();
//        NotificationService service = new NotificationService();
//        System.out.println(service.countUnreadNotifications(1));
//        service.create(1, NotificationType.FRIEND_REQUEST, "ahmed sent you a friend request");
//        System.out.println(service.countUnreadNotifications(1));

//System.out.println(service.listNotifications(1));

//System.out.println(service.countUnreadNotifications(1));
//System.out.println(service.markRead(1, 1));    
//System.out.println(service.markRead(2, 1));    
//System.out.println(service.countUnreadNotifications(1));

// System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
//        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_MARK_READ, "{\"notificationId\":8}"));
//        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));

   NotificationHandler handler = new NotificationHandler();
        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_MARK_READ, "{\"notificationId\":8}"));
        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
        Database.stop();
    }
}
