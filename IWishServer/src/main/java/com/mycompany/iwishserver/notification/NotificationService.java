/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author ranamustafa
 */
public class NotificationService {

    public String listNotifications(long userId) {
        return "";
    }

    public String markRead(long userId, long notificationId) {
        return "";
    }

    public int countUnreadNotifications(long userId) {
        String sql = "SELECT COUNT(*) FROM notification WHERE recipient_id = ? AND is_read = FALSE";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return -1;
        }
    }

    public void create(long userId, NotificationType type, String body) {
        String sql = "INSERT INTO notification (recipient_id, type, body) VALUES (?, ?, ?)";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            preparedStatement.setString(2, type.name());
            preparedStatement.setString(3, body);
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
        }

    }

}
