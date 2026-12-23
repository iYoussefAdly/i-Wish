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
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 *
 * @author ranamustafa
 */
public class NotificationService {

    public String listNotifications(long userId) {
        String sql = "SELECT notification_id, type, body, is_read, created_at FROM notification "
                + "WHERE recipient_id = ?  ORDER BY notification_id DESC LIMIT 50";
        try (Connection connection = Database.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) 
        {   
            preparedStatement.setLong(1, userId);
            JsonArray result = new JsonArray();
            try(ResultSet rs = preparedStatement.executeQuery()) {
                while(rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("notificationId",  rs.getLong("notification_id"));
                    item.addProperty("type", rs.getString("type"));
                    item.addProperty("body", rs.getString("body"));
                    item.addProperty("isRead", rs.getBoolean("is_read"));
                    item.addProperty("createdAt", rs.getString("created_at"));
                    result.add(item);   
                } 
            }
            return result.toString();   
        } catch (SQLException ex)  {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }       
    }

    public String markRead(long userId, long notificationId) {
        String sql = "UPDATE notification SET is_read = TRUE WHERE notification_id = ? AND recipient_id = ?";
        try (Connection connection = Database.getConnection(); 
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, notificationId);
            preparedStatement.setLong(2, userId);
            return preparedStatement.executeUpdate() == 1 ? "OK" : "NOT_FOUND";
            
        }catch (SQLException ex){
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public int countUnreadNotifications(long userId) {
        String sql = "SELECT COUNT(*) FROM notification WHERE recipient_id = ? AND is_read = FALSE";
        try (Connection connection = Database.getConnection(); 
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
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
