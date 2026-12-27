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
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.Notifier;
import java.sql.Statement;
import java.sql.Types;

/**
 *
 * @author ranamustafa
 */
public class NotificationService {

    public String listNotifications(long userId) {
        String sql = "SELECT n.notification_id, n.type, n.body, n.is_read, n.created_at, "
                + "n.actor_id, n.wish_item_id, u.avatar_id, ci.name AS item_name, "
                + "(n.type = 'GIFT_RECEIVED' AND wi.status = 'COMPLETED' "
                + "AND wl.owner_id = n.recipient_id) AS can_celebrate, "
                + "(n.type = 'FRIEND_REQUEST' AND f.status = 'PENDING' "
                + "AND n.notification_id = (SELECT MAX(n2.notification_id) FROM notification n2 "
                + "WHERE n2.recipient_id = n.recipient_id AND n2.actor_id = n.actor_id "
                + "AND n2.type = 'FRIEND_REQUEST')) AS can_respond "
                + "FROM notification n "
                + "LEFT JOIN user_app u ON u.user_id = n.actor_id "
                + "LEFT JOIN wish_item wi ON wi.wish_item_id = n.wish_item_id "
                + "LEFT JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "LEFT JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "LEFT JOIN friendship f ON f.user_low_id = LEAST(n.actor_id, n.recipient_id) "
                + "AND f.user_high_id = GREATEST(n.actor_id, n.recipient_id) "
                + "AND f.requester_id = n.actor_id "
                + "WHERE n.recipient_id = ? ORDER BY n.notification_id DESC LIMIT 50";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            JsonArray result = new JsonArray();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("notificationId", rs.getLong("notification_id"));
                    item.addProperty("type", rs.getString("type"));
                    item.addProperty("body", rs.getString("body"));
                    item.addProperty("isRead", rs.getBoolean("is_read"));
                    item.addProperty("createdAt", rs.getString("created_at"));
                    item.addProperty("actorId", rs.getLong("actor_id"));
                    item.addProperty("avatarId", rs.getLong("avatar_id"));
                    long wishItemId = rs.getLong("wish_item_id");
                    if (rs.wasNull()) {
                        item.add("wishItemId", JsonNull.INSTANCE);
                    } else {
                        item.addProperty("wishItemId", wishItemId);
                    }
                    String itemName = rs.getString("item_name");
                    if (itemName == null) {
                        item.add("itemName", JsonNull.INSTANCE);
                    } else {
                        item.addProperty("itemName", itemName);
                    }
                    item.addProperty("canCelebrate", rs.getBoolean("can_celebrate"));
                    item.addProperty("canRespond", rs.getBoolean("can_respond"));
                    result.add(item);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String markRead(long userId, long notificationId) {
        String sql = "UPDATE notification SET is_read = TRUE WHERE notification_id = ? AND recipient_id = ?";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, notificationId);
            preparedStatement.setLong(2, userId);
            return preparedStatement.executeUpdate() == 1 ? "OK" : "NOT_FOUND";

        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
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

    public long create(Connection conn, long recipientId, NotificationType type,
            Long actorId, Long wishItemId, String body) throws SQLException {
        String sql = "INSERT INTO notification (recipient_id, type, actor_id, wish_item_id, body) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setLong(1, recipientId);
            preparedStatement.setString(2, type.name());

            if (actorId == null) {
                preparedStatement.setNull(3, Types.BIGINT);
            } else {
                preparedStatement.setLong(3, actorId);
            }

            if (wishItemId == null) {
                preparedStatement.setNull(4, Types.BIGINT);
            } else {
                preparedStatement.setLong(4, wishItemId);
            }

            preparedStatement.setString(5, body);
            preparedStatement.executeUpdate();
            try (ResultSet rs = preparedStatement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
                throw new SQLException("No generated key returned for notification.");
            }
        }
    }

    public String delete(long userId, long notificationId) {
        String sql = "DELETE FROM notification WHERE notification_id = ? AND recipient_id = ?";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, notificationId);
            preparedStatement.setLong(2, userId);
            return preparedStatement.executeUpdate() == 1 ? "OK" : "NOT_FOUND";
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public void create(long userId, NotificationType type, long actorId, String body) {
        try (Connection connection = Database.getConnection()) {
            create(connection, userId, type, actorId, null, body);
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
        }
        Notifier.push(userId, "NOTIFICATIONS_CHANGED");
    }

}
