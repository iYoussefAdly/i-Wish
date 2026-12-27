/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ranamustafa
 */
public class GiftChatService {

    private static final int MAX_BODY_LENGTH = 2000;

    private static final String MEMBERS_OF_ITEM
            = "SELECT CASE WHEN f.user_low_id = wl.owner_id THEN f.user_high_id ELSE f.user_low_id END AS member_id "
            + "FROM wish_item wi "
            + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
            + "JOIN friendship f ON f.status = 'ACCEPTED' "
            + "AND (f.user_low_id = wl.owner_id OR f.user_high_id = wl.owner_id) "
            + "WHERE wi.wish_item_id = ? AND wi.status = 'ACTIVE' "
            + "AND EXISTS (SELECT 1 FROM contribution co WHERE co.wish_item_id = wi.wish_item_id "
            + "AND co.status = 'ACTIVE' AND co.contributor_id = "
            + "CASE WHEN f.user_low_id = wl.owner_id THEN f.user_high_id ELSE f.user_low_id END) "
            + "AND (SELECT COUNT(DISTINCT cn.contributor_id) FROM contribution cn "
            + "WHERE cn.wish_item_id = wi.wish_item_id AND cn.status = 'ACTIVE') >= 2";

    public String list(long userId) {
        String sql = "SELECT wi.wish_item_id, ci.name AS item_name, o.user_id AS owner_id, o.display_name AS owner_name, "
                + "m.message_id, m.sender_id, m.body, m.sent_at, "
                + "(SELECT COUNT(*) FROM message u WHERE u.conversation_id = c.conversation_id "
                + "AND u.sender_id <> ? AND u.message_id > COALESCE(cm.last_read_message_id, 0)) AS unread "
                + "FROM friendship f "
                + "JOIN user_app o ON o.user_id = CASE WHEN f.user_low_id = ? THEN f.user_high_id ELSE f.user_low_id END "
                + "JOIN wish_list wl ON wl.owner_id = o.user_id "
                + "JOIN wish_item wi ON wi.wish_list_id = wl.wish_list_id AND wi.status = 'ACTIVE' "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "LEFT JOIN conversation c ON c.wish_item_id = wi.wish_item_id "
                + "LEFT JOIN conversation_member cm ON cm.conversation_id = c.conversation_id AND cm.user_id = ? "
                + "LEFT JOIN message m ON m.message_id = "
                + "(SELECT MAX(message_id) FROM message WHERE conversation_id = c.conversation_id) "
                + "WHERE f.status = 'ACCEPTED' AND (f.user_low_id = ? OR f.user_high_id = ?) "
                + "AND EXISTS (SELECT 1 FROM contribution co WHERE co.wish_item_id = wi.wish_item_id "
                + "AND co.status = 'ACTIVE' AND co.contributor_id = ?) "
                + "AND (SELECT COUNT(DISTINCT cn.contributor_id) FROM contribution cn "
                + "WHERE cn.wish_item_id = wi.wish_item_id AND cn.status = 'ACTIVE') >= 2 "
                + "ORDER BY m.message_id DESC, o.display_name, ci.name";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 6; i++) {
                ps.setLong(i, userId);
            }
            JsonArray result = new JsonArray();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("wishItemId", rs.getLong("wish_item_id"));
                    item.addProperty("itemName", rs.getString("item_name"));
                    item.addProperty("ownerId", rs.getLong("owner_id"));
                    item.addProperty("ownerName", rs.getString("owner_name"));
                    item.addProperty("messageId", rs.getLong("message_id"));
                    item.addProperty("senderId", rs.getLong("sender_id"));
                    item.addProperty("body", rs.getString("body"));
                    item.addProperty("sentAt", rs.getString("sent_at"));
                    item.addProperty("unread", rs.getInt("unread"));
                    result.add(item);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    public List<Long> members(long wishItemId) {
        List<Long> members = new ArrayList<>();
        try (Connection conn = Database.getConnection()) {
            members = members(conn, wishItemId);
        } catch (SQLException ex) {
            dbError(ex);
        }
        return members;
    }

    public String send(long userId, long wishItemId, String body) {
        String cleanBody = body == null ? "" : body.trim();
        if (cleanBody.isEmpty() || cleanBody.length() > MAX_BODY_LENGTH) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            if (!members(conn, wishItemId).contains(userId)) {
                return "NOT_ALLOWED";
            }
            long conversationId = openConversation(conn, wishItemId, userId);
            long messageId;
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO message (conversation_id, sender_id, body) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setLong(1, conversationId);
                ps.setLong(2, userId);
                ps.setString(3, cleanBody);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    messageId = keys.getLong(1);
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(selectMessages("m.message_id = ?"))) {
                ps.setLong(1, messageId);
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    return toJson(rs, wishItemId).toString();
                }
            }
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    public String history(long userId, long wishItemId, long beforeMessageId, int limit) {
        int safeLimit = limit <= 0 || limit > 100 ? 50 : limit;
        String sql = selectMessages("c.wish_item_id = ? AND m.message_id < ?")
                + " ORDER BY m.message_id DESC LIMIT ?";
        try (Connection conn = Database.getConnection()) {
            if (!members(conn, wishItemId).contains(userId)) {
                return "NOT_ALLOWED";
            }
            List<JsonObject> newestFirst = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, wishItemId);
                ps.setLong(2, beforeMessageId > 0 ? beforeMessageId : Long.MAX_VALUE);
                ps.setInt(3, safeLimit);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        newestFirst.add(toJson(rs, wishItemId));
                    }
                }
            }
            JsonArray result = new JsonArray();
            for (int i = newestFirst.size() - 1; i >= 0; i--) {
                result.add(newestFirst.get(i));
            }
            return result.toString();
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    public String markRead(long userId, long wishItemId) {
        try (Connection conn = Database.getConnection()) {
            if (!members(conn, wishItemId).contains(userId)) {
                return "NOT_ALLOWED";
            }
            long conversationId = openConversation(conn, wishItemId, userId);
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE conversation_member SET last_read_message_id = "
                    + "(SELECT COALESCE(MAX(message_id), 0) FROM message WHERE conversation_id = ?) "
                    + "WHERE conversation_id = ? AND user_id = ?")) {
                ps.setLong(1, conversationId);
                ps.setLong(2, conversationId);
                ps.setLong(3, userId);
                ps.executeUpdate();
            }
            return "OK";
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    private List<Long> members(Connection conn, long wishItemId) throws SQLException {
        List<Long> members = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(MEMBERS_OF_ITEM)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    members.add(rs.getLong("member_id"));
                }
            }
        }
        return members;
    }

    private long openConversation(Connection conn, long wishItemId, long userId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT IGNORE INTO conversation (type, wish_item_id) VALUES ('GIFT', ?)")) {
            ps.setLong(1, wishItemId);
            ps.executeUpdate();
        }
        long conversationId;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT conversation_id FROM conversation WHERE wish_item_id = ?")) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                conversationId = rs.getLong(1);
            }
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT IGNORE INTO conversation_member (conversation_id, user_id) VALUES (?, ?)")) {
            ps.setLong(1, conversationId);
            ps.setLong(2, userId);
            ps.executeUpdate();
        }
        return conversationId;
    }

    private String selectMessages(String where) {
        return "SELECT m.message_id, m.sender_id, u.display_name, m.body, m.sent_at "
                + "FROM message m "
                + "JOIN conversation c ON c.conversation_id = m.conversation_id "
                + "JOIN user_app u ON u.user_id = m.sender_id "
                + "WHERE " + where;
    }

    private JsonObject toJson(ResultSet rs, long wishItemId) throws SQLException {
        JsonObject message = new JsonObject();
        message.addProperty("wishItemId", wishItemId);
        message.addProperty("messageId", rs.getLong("message_id"));
        message.addProperty("senderId", rs.getLong("sender_id"));
        message.addProperty("senderName", rs.getString("display_name"));
        message.addProperty("body", rs.getString("body"));
        message.addProperty("sentAt", rs.getString("sent_at"));
        return message;
    }

    private String dbError(SQLException ex) {
        System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
        return "DB_ERROR";
    }
}
