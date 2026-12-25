package com.mycompany.iwishserver.chat;

/**
 *
 * @author youssef adly
 */
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChatService {

    private static final int MAX_BODY_LENGTH = 2000;

    private static final String CHECK_FRIENDSHIP_SQL
            = "SELECT 1 FROM friendship WHERE user_low_id = ? AND user_high_id = ? AND status = 'ACCEPTED' LIMIT 1";

    private static final String FIND_DIRECT_CONVERSATION_SQL
            = "SELECT conversation_id FROM conversation "
            + "WHERE type = 'DIRECT' AND user_low_id = ? AND user_high_id = ? LIMIT 1";

    private static final String INSERT_DIRECT_CONVERSATION_SQL
            = "INSERT INTO conversation (type, user_low_id, user_high_id) VALUES ('DIRECT', ?, ?)";

    private static final String INSERT_MEMBER_SQL
            = "INSERT IGNORE INTO conversation_member (conversation_id, user_id) VALUES (?, ?), (?, ?)";

    private static final String INSERT_MESSAGE_SQL
            = "INSERT INTO message (conversation_id, sender_id, body) VALUES (?, ?, ?)";

    private static final String SELECT_SENT_AT_SQL
            = "SELECT sent_at FROM message WHERE message_id = ?";
    private static final int DEFAULT_HISTORY_LIMIT = 50;
    private static final int MAX_HISTORY_LIMIT = 100;

    private static final String SELECT_HISTORY_LATEST_SQL
            = "SELECT message_id, conversation_id, sender_id, body, sent_at "
            + "FROM message WHERE conversation_id = ? "
            + "ORDER BY message_id DESC LIMIT ?";

    private static final String SELECT_HISTORY_BEFORE_SQL
            = "SELECT message_id, conversation_id, sender_id, body, sent_at "
            + "FROM message WHERE conversation_id = ? AND message_id < ? "
            + "ORDER BY message_id DESC LIMIT ?";

    public String sendDirectMessage(long senderId, long recipientId, String body) {
        if (senderId <= 0 || recipientId <= 0 || senderId == recipientId || body == null) {
            return "INVALID_INPUT";
        }
        String cleanBody = body.trim();
        if (cleanBody.isEmpty() || cleanBody.length() > MAX_BODY_LENGTH) {
            return "INVALID_INPUT";
        }

        long lowId = Math.min(senderId, recipientId);
        long highId = Math.max(senderId, recipientId);

        try (Connection conn = Database.getConnection()) {
            if (!areFriends(conn, lowId, highId)) {
                return "NOT_FRIENDS";
            }

            conn.setAutoCommit(false);
            try {
                long conversationId = findOrCreateDirectConversation(conn, lowId, highId);
                ensureMembers(conn, conversationId, lowId, highId);
                long messageId = insertMessage(conn, conversationId, senderId, cleanBody);
                String sentAt = loadSentAt(conn, messageId);
                conn.commit();

                JsonObject result = new JsonObject();
                result.addProperty("messageId", messageId);
                result.addProperty("conversationId", conversationId);
                result.addProperty("senderId", senderId);
                result.addProperty("recipientId", recipientId);
                result.addProperty("body", cleanBody);
                result.addProperty("sentAt", sentAt);
                return result.toString();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    protected boolean areFriends(Connection conn, long lowId, long highId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(CHECK_FRIENDSHIP_SQL)) {
            ps.setLong(1, lowId);
            ps.setLong(2, highId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    protected Long findDirectConversationId(Connection conn, long lowId, long highId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(FIND_DIRECT_CONVERSATION_SQL)) {
            ps.setLong(1, lowId);
            ps.setLong(2, highId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong("conversation_id") : null;
            }
        }
    }

    protected long findOrCreateDirectConversation(Connection conn, long lowId, long highId) throws SQLException {
        Long existingId = findDirectConversationId(conn, lowId, highId);
        if (existingId != null) {
            return existingId;
        }
        try (PreparedStatement ps = conn.prepareStatement(INSERT_DIRECT_CONVERSATION_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, lowId);
            ps.setLong(2, highId);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
        } catch (SQLIntegrityConstraintViolationException ex) {
            Long raceId = findDirectConversationId(conn, lowId, highId);
            if (raceId != null) {
                return raceId;
            }
            throw ex;
        }
        throw new SQLException("Creating direct conversation failed, no ID obtained.");
    }

    private void ensureMembers(Connection conn, long conversationId, long lowId, long highId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_MEMBER_SQL)) {
            ps.setLong(1, conversationId);
            ps.setLong(2, lowId);
            ps.setLong(3, conversationId);
            ps.setLong(4, highId);
            ps.executeUpdate();
        }
    }

    private long insertMessage(Connection conn, long conversationId, long senderId, String body) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_MESSAGE_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, conversationId);
            ps.setLong(2, senderId);
            ps.setString(3, body);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
        }
        throw new SQLException("Inserting message failed, no ID obtained.");
    }

    private String loadSentAt(Connection conn, long messageId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SELECT_SENT_AT_SQL)) {
            ps.setLong(1, messageId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("sent_at") : "";
            }
        }
    }

    public String getSummary(long userId) {
        String sql = "SELECT CASE WHEN c.user_low_id = ? THEN c.user_high_id ELSE c.user_low_id END AS friend_id, "
                + "m.message_id, m.sender_id, m.body, m.sent_at, "
                + "(SELECT COUNT(*) FROM message u WHERE u.conversation_id = c.conversation_id "
                + "AND u.sender_id <> cm.user_id AND u.message_id > cm.last_read_message_id) AS unread "
                + "FROM conversation c "
                + "JOIN conversation_member cm ON cm.conversation_id = c.conversation_id AND cm.user_id = ? "
                + "JOIN message m ON m.message_id = "
                + "(SELECT MAX(message_id) FROM message WHERE conversation_id = c.conversation_id) "
                + "WHERE c.type = 'DIRECT' AND EXISTS (SELECT 1 FROM friendship f "
                + "WHERE f.user_low_id = c.user_low_id AND f.user_high_id = c.user_high_id "
                + "AND f.status = 'ACCEPTED')";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.setLong(2, userId);
            JsonArray result = new JsonArray();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("friendId", rs.getLong("friend_id"));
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
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String markRead(long userId, long friendId) {
        String sql = "UPDATE conversation_member cm "
                + "JOIN conversation c ON c.conversation_id = cm.conversation_id "
                + "SET cm.last_read_message_id = "
                + "(SELECT COALESCE(MAX(m.message_id), 0) FROM message m WHERE m.conversation_id = c.conversation_id) "
                + "WHERE cm.user_id = ? AND c.type = 'DIRECT' AND c.user_low_id = ? AND c.user_high_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.setLong(2, Math.min(userId, friendId));
            ps.setLong(3, Math.max(userId, friendId));
            ps.executeUpdate();
            return "OK";
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String getDirectHistory(long userId, long friendId, long beforeMessageId, int limit) {
        if (userId <= 0 || friendId <= 0 || userId == friendId) {
            return "INVALID_INPUT";
        }
        int safeLimit = (limit <= 0 || limit > MAX_HISTORY_LIMIT) ? DEFAULT_HISTORY_LIMIT : limit;
        long lowId = Math.min(userId, friendId);
        long highId = Math.max(userId, friendId);

        try (Connection conn = Database.getConnection()) {
            Long conversationId = findDirectConversationId(conn, lowId, highId);
            if (conversationId == null) {
                return "[]";
            }

            String sql = beforeMessageId > 0 ? SELECT_HISTORY_BEFORE_SQL : SELECT_HISTORY_LATEST_SQL;
            List<JsonObject> items = new ArrayList<>();

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, conversationId);
                if (beforeMessageId > 0) {
                    ps.setLong(2, beforeMessageId);
                    ps.setInt(3, safeLimit);
                } else {
                    ps.setInt(2, safeLimit);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        JsonObject item = new JsonObject();
                        item.addProperty("messageId", rs.getLong("message_id"));
                        item.addProperty("conversationId", rs.getLong("conversation_id"));
                        item.addProperty("senderId", rs.getLong("sender_id"));
                        item.addProperty("body", rs.getString("body"));
                        item.addProperty("sentAt", rs.getString("sent_at"));
                        items.add(item);
                    }
                }
            }
            Collections.reverse(items);
            JsonArray result = new JsonArray();
            for (JsonObject item : items) {
                result.add(item);
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }
}
