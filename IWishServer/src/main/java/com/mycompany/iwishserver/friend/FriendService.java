/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.Notifier;
import com.mycompany.iwishserver.db.Database;
import com.mycompany.iwishserver.notification.NotificationService;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author ranamustafa
 */
public class FriendService {

    private final NotificationService notifications = new NotificationService();

    public String listFriends(long userId) {

        String sql = "SELECT u.user_id, u.display_name, u.avatar_id FROM friendship f "
                + "JOIN user_app u ON u.user_id = IF(f.user_low_id = ?, f.user_high_id, f.user_low_id) "
                + "WHERE f.status = 'ACCEPTED' AND (f.user_low_id = ? OR f.user_high_id = ?) "
                + "ORDER BY u.display_name";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, userId);
            preparedStatement.setLong(3, userId);
            StringBuilder result = new StringBuilder();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(",");
                    }
                    result.append(rs.getLong("user_id")).append(":")
                            .append(rs.getString("display_name").replaceAll("[,:]", " ")).append(":")
                            .append(rs.getLong("avatar_id")).append(":")
                            .append(Notifier.isOnline(rs.getLong("user_id")) ? 1 : 0);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String listRequests(long userId) {
        String sql = "SELECT u.user_id, u.display_name, u.avatar_id FROM friendship f "
                + "JOIN user_app u ON u.user_id = f.requester_id "
                + "WHERE f.status = 'PENDING' AND (f.user_low_id = ? OR f.user_high_id = ?) "
                + "AND f.requester_id <> ?";

        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, userId);
            preparedStatement.setLong(3, userId);
            StringBuilder result = new StringBuilder();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(",");
                    }
                    result.append(rs.getLong("user_id")).append(":")
                            .append(rs.getString("display_name").replaceAll("[,:]", " ")).append(":")
                            .append(rs.getLong("avatar_id"));
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " _ " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String sendRequest(long fromId, long toId) {

        if (fromId == toId) {
            return "INVALID_INPUT";
        }
        String sql = "INSERT INTO friendship (user_low_id, user_high_id, requester_id) VALUES (?, ?, ?)";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, Math.min(fromId, toId));
            preparedStatement.setLong(2, Math.max(fromId, toId));
            preparedStatement.setLong(3, fromId);
            preparedStatement.executeUpdate();
            notifications.create(toId, NotificationType.FRIEND_REQUEST, fromId, nameOf(fromId) + " sent you a friend request");
            return "OK";
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1062) {
                return "ALREADY_EXISTS";
            }
            if (ex.getErrorCode() == 1452) {
                return "USER_NOT_FOUND";
            }
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }

    }

    public String respondToRequest(long requesterId, long userId, boolean accept) {
        String where = "WHERE user_low_id = ? AND user_high_id = ? AND requester_id = ? AND status = 'PENDING'";
        String sql;
        if (accept) {
            sql = "UPDATE friendship SET status = 'ACCEPTED', accepted_at = CURRENT_TIMESTAMP(3) " + where;
        } else {
            sql = "DELETE FROM friendship " + where;
        }
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, Math.min(requesterId, userId));
            preparedStatement.setLong(2, Math.max(requesterId, userId));
            preparedStatement.setLong(3, requesterId);
            if (preparedStatement.executeUpdate() != 1) {
                return "NOT_FOUND";
            }
            if (accept) {
                notifications.create(requesterId, NotificationType.FRIEND_ACCEPTED, userId, nameOf(userId) + " accepted your friend request");

            }
            return "OK";

        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }

    }

    public String removeFriend(long userId, long friendId) {
        String sql = "DELETE FROM friendship WHERE user_low_id = ? AND user_high_id = ? AND status = 'ACCEPTED'";
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setLong(1, Math.min(userId, friendId));
                preparedStatement.setLong(2, Math.max(userId, friendId));
                if (preparedStatement.executeUpdate() != 1) {
                    connection.rollback();
                    return "NOT_FOUND";
                }
                refund(connection, userId, friendId);
                connection.commit();
                return "OK";
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    private void refund(Connection connection, long userId, long friendId) throws SQLException {
        String sql = "SELECT co.contribution_id, co.contributor_id, co.amount, co.wish_item_id, "
                + "wl.owner_id, ci.name AS item_name "
                + "FROM contribution co "
                + "JOIN wish_item wi ON wi.wish_item_id = co.wish_item_id "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "WHERE wi.status = 'ACTIVE' AND co.status = 'ACTIVE' "
                + "AND ((wl.owner_id = ? AND co.contributor_id = ?) "
                + "OR (wl.owner_id = ? AND co.contributor_id = ?)) FOR UPDATE";
        try (PreparedStatement find = connection.prepareStatement(sql); PreparedStatement update = connection.prepareStatement(
                "UPDATE contribution SET status = 'REFUNDED' WHERE contribution_id = ?")) {
            find.setLong(1, userId);
            find.setLong(2, friendId);
            find.setLong(3, friendId);
            find.setLong(4, userId);
            try (ResultSet rs = find.executeQuery()) {
                while (rs.next()) {
                    update.setLong(1, rs.getLong("contribution_id"));
                    update.executeUpdate();
                    String body = "Your contribution of " + rs.getBigDecimal("amount").toPlainString()
                            + " for \"" + rs.getString("item_name") + "\" has been refunded because you and "
                            + nameOf(rs.getLong("owner_id")) + " are no longer friends.";
                    notifications.create(connection, rs.getLong("contributor_id"),
                            NotificationType.CONTRIBUTION_REFUNDED, userId, rs.getLong("wish_item_id"), body);
                }
            }
        }
    }

    public String searchUsers(long userId, String text) {
        String sql = "SELECT u.user_id, u.display_name, u.avatar_id, "
                + "CASE WHEN f.status IS NULL THEN 'NONE' "
                + "WHEN f.status = 'ACCEPTED' THEN 'FRIEND' "
                + "WHEN f.requester_id = ? THEN 'SENT' "
                + "ELSE 'RECEIVED' END AS relation "
                + "FROM user_app u LEFT JOIN friendship f "
                + "ON f.user_low_id = LEAST(u.user_id, ?) AND f.user_high_id = GREATEST(u.user_id, ?) "
                + "WHERE u.user_id <> ? AND u.is_active = TRUE "
                + "AND (u.display_name LIKE ? OR u.email LIKE ?) "
                + "ORDER BY u.display_name";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
                preparedStatement.setLong(i, userId);
            }
            String safe = text.trim().replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
            String pattern = "%" + safe + "%";
            preparedStatement.setString(5, pattern);
            preparedStatement.setString(6, pattern);
            StringBuilder result = new StringBuilder();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(",");
                    }
                    result.append(rs.getLong("user_id")).append(":")
                           .append(rs.getString("display_name").replaceAll("[,:]", " ")).append(":")
                            .append(rs.getLong("avatar_id")).append(":")
                            .append(rs.getString("relation"));
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    private String nameOf(long userId) {
        String sql = "SELECT display_name FROM user_app WHERE user_id = ? ";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next() ? rs.getString(1) : "Someone";

            }
        } catch (SQLException ex) {
            return "Someone";
        }

    }
}
