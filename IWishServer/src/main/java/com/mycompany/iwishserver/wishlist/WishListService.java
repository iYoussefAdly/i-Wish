package com.mycompany.iwishserver.wishlist;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.contribution.CancelResult;
import com.mycompany.iwishserver.contribution.ContributionService;
import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class WishListService {

    private final ContributionService contributionService = new ContributionService();

    public String items(long ownerId) {
        String sql = "SELECT wi.wish_item_id, wi.item_id, c.name, c.category, wi.target_price, "
                + "p.raised, p.remaining "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item c ON c.item_id = wi.item_id "
                + "JOIN wish_item_progress p ON p.wish_item_id = wi.wish_item_id "
                + "WHERE wl.owner_id = ? AND wl.is_active = TRUE AND wi.status IN ('ACTIVE', 'COMPLETED') "
                + "ORDER BY wi.wish_item_id";
        StringBuilder result = new StringBuilder();
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(';');
                    }
                    result.append(rs.getLong("wish_item_id")).append('|')
                            .append(rs.getLong("item_id")).append('|')
                            .append(escape(rs.getString("name"))).append('|')
                            .append(escape(rs.getString("category"))).append('|')
                            .append(rs.getBigDecimal("target_price").toPlainString()).append('|')
                            .append(rs.getBigDecimal("raised").toPlainString()).append('|')
                            .append(rs.getBigDecimal("remaining").toPlainString());
                    if (rs.getBigDecimal("remaining").signum() == 0) {
                        // "mine" is always 0 for the owner, then the names of the givers
                        result.append("|0|").append(givers(conn, rs.getLong("wish_item_id")));
                    }
                }
            }
            return result.length() == 0 ? "EMPTY" : "OK|" + result;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load wish items: " + e.getMessage(), e);
        }
    }

//      Names of everyone who paid for this gift, in order of first contribution.
    private List<String> giverNames(Connection conn, long wishItemId) throws SQLException {
        String sql = "SELECT u.display_name FROM contribution co "
                + "JOIN user_app u ON u.user_id = co.contributor_id "
                + "WHERE co.wish_item_id = ? AND co.status = 'ACTIVE' "
                + "GROUP BY u.user_id, u.display_name ORDER BY MIN(co.contribution_id)";
        List<String> names = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString(1);
                    names.add(name == null ? "" : name.trim());
                }
            }
        }
        return names;
    }

    // Names of everyone who paid for this gift, tab separated, for the protocol.
    private String givers(Connection conn, long wishItemId) throws SQLException {
        List<String> escaped = new ArrayList<>();
        for (String name : giverNames(conn, wishItemId)) {
            escaped.add(escape(name).replace("\t", " "));
        }
        return String.join("\t", escaped);
    }

    /** Celebration details for the owner of a fully funded wish item. */
    public String celebration(long userId, long wishItemId) {
        if (userId <= 0) {
            return celebrationError("UNAUTHENTICATED", "Sign in first.");
        }
        if (wishItemId <= 0) {
            return celebrationError("VALIDATION", "wishItemId must be a positive number.");
        }
        String sql = "SELECT wl.owner_id, wi.status, ci.name "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "WHERE wi.wish_item_id = ?";
        try (Connection conn = Database.getConnection()) {
            long ownerId;
            String status;
            String itemName;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, wishItemId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return celebrationError("NOT_FOUND", "This gift could not be found.");
                    }
                    ownerId = rs.getLong("owner_id");
                    status = rs.getString("status");
                    itemName = rs.getString("name");
                }
            }
            if (ownerId != userId) {
                return celebrationError("FORBIDDEN", "Only the owner of this wish can open its celebration.");
            }
            if (!"COMPLETED".equals(status)) {
                return celebrationError("CONFLICT", "This gift is not fully funded yet.");
            }
            JsonArray givers = new JsonArray();
            for (String name : giverNames(conn, wishItemId)) {
                if (!name.isBlank()) {
                    givers.add(name);
                }
            }
            JsonObject out = new JsonObject();
            out.addProperty("ok", true);
            out.addProperty("wishItemId", wishItemId);
            out.addProperty("itemName", itemName == null ? "" : itemName);
            out.add("givers", givers);
            return out.toString();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load celebration: " + e.getMessage(), e);
        }
    }

    private static String celebrationError(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode);
        out.addProperty("message", message);
        return out.toString();
    }

    public String addItem(long ownerId, long itemId) {
        if (itemId <= 0) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            long listId = activeListId(conn, ownerId);
            if (listId == 0L) {
                return "NO_LIST";
            }
            BigDecimal price;
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT price, is_hidden FROM catalog_item WHERE item_id = ?")) {
                ps.setLong(1, itemId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next() || rs.getBoolean("is_hidden")) {
                        return "NOT_FOUND";
                    }
                    price = rs.getBigDecimal("price");
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT wish_item_id FROM wish_item "
                    + "WHERE wish_list_id = ? AND item_id = ? AND status = 'ACTIVE'")) {
                ps.setLong(1, listId);
                ps.setLong(2, itemId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return "ALREADY_ADDED";
                    }
                }
            }
            String sql = "INSERT INTO wish_item (wish_list_id, item_id, target_price, status) "
                    + "VALUES (?, ?, ?, 'ACTIVE')";
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setLong(1, listId);
                ps.setLong(2, itemId);
                ps.setBigDecimal(3, price);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    long wishItemId = keys.next() ? keys.getLong(1) : 0L;
                    return "OK|" + wishItemId + "|" + itemId + "|" + price.toPlainString();
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not add wish item: " + e.getMessage(), e);
        }
    }

    public CancelResult removeItem(long ownerId, long wishItemId) {
        CancelResult result = contributionService.cancelWishItem(ownerId, wishItemId);
        if (!result.ok()) {
            return result;
        }
        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);
            try {
                purgeItem(conn, wishItemId);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not remove wish item: " + e.getMessage(), e);
        }
        return result;
    }

    public String get(long ownerId) {
        String sql = "SELECT wish_list_id, title FROM wish_list WHERE owner_id = ? AND is_active = TRUE";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return "NONE";
                }
                return "OK|" + rs.getLong("wish_list_id") + "|" + rs.getString("title");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load wish list: " + e.getMessage(), e);
        }
    }

    public String save(long ownerId, String title) {
        if (title == null || title.isBlank() || title.trim().length() > 80) {
            return "INVALID_INPUT";
        }
        String cleanTitle = title.trim();
        try (Connection conn = Database.getConnection()) {
            long id = 0L;
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT wish_list_id FROM wish_list WHERE owner_id = ?")) {
                ps.setLong(1, ownerId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        id = rs.getLong(1);
                    }
                }
            }
            if (id == 0L) {
                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO wish_list (owner_id, title, is_active) VALUES (?, ?, TRUE)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setLong(1, ownerId);
                    ps.setString(2, cleanTitle);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        id = keys.next() ? keys.getLong(1) : 0L;
                    }
                }
            } else {
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE wish_list SET title = ?, is_active = TRUE WHERE wish_list_id = ?")) {
                    ps.setString(1, cleanTitle);
                    ps.setLong(2, id);
                    ps.executeUpdate();
                }
            }
            return "OK|" + id + "|" + cleanTitle;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save wish list: " + e.getMessage(), e);
        }
    }

    public String delete(long ownerId) {
        String select = "SELECT wi.wish_item_id, wi.status FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "WHERE wl.owner_id = ?";
        try (Connection conn = Database.getConnection()) {
            List<Long> allIds = new ArrayList<>();
            List<Long> activeIds = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(select)) {
                ps.setLong(1, ownerId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        allIds.add(rs.getLong("wish_item_id"));
                        if ("ACTIVE".equals(rs.getString("status"))) {
                            activeIds.add(rs.getLong("wish_item_id"));
                        }
                    }
                }
            }
            for (long wishItemId : activeIds) {
                if (!contributionService.cancelWishItem(ownerId, wishItemId).ok()) {
                    return "ERROR";
                }
            }
            conn.setAutoCommit(false);
            try {
                for (long wishItemId : allIds) {
                    purgeItem(conn, wishItemId);
                }
                int deleted;
                try (PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM wish_list WHERE owner_id = ?")) {
                    ps.setLong(1, ownerId);
                    deleted = ps.executeUpdate();
                }
                conn.commit();
                return deleted > 0 ? "OK" : "NONE";
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete wish list: " + e.getMessage(), e);
        }
    }

    private void purgeItem(Connection conn, long wishItemId) throws SQLException {
        String[] statements = {
            "DELETE FROM contribution WHERE wish_item_id = ?",
            "UPDATE notification SET wish_item_id = NULL WHERE wish_item_id = ?",
            "DELETE FROM message WHERE conversation_id IN "
            + "(SELECT conversation_id FROM conversation WHERE wish_item_id = ?)",
            "DELETE FROM conversation_member WHERE conversation_id IN "
            + "(SELECT conversation_id FROM conversation WHERE wish_item_id = ?)",
            "DELETE FROM conversation WHERE wish_item_id = ?",
            "DELETE FROM wish_item WHERE wish_item_id = ?"
        };
        for (String sql : statements) {
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, wishItemId);
                ps.executeUpdate();
            }
        }
    }

    private boolean areFriends(Connection conn, long userId, long otherUserId) throws SQLException {
        String sql = "SELECT 1 FROM friendship WHERE status = 'ACCEPTED' "
                + "AND ((user_low_id = ? AND user_high_id = ?) "
                + "OR  (user_low_id = ? AND user_high_id = ?))";
        long low = Math.min(userId, otherUserId);
        long high = Math.max(userId, otherUserId);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, low);
            ps.setLong(2, high);
            ps.setLong(3, low);
            ps.setLong(4, high);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public String friendList(long userId, long friendUserId) {
        if (friendUserId <= 0 || friendUserId == userId) {
            return "INVALID_INPUT";
        }
        String sql = "SELECT wl.title, u.display_name FROM wish_list wl "
                + "JOIN user_app u ON u.user_id = wl.owner_id "
                + "WHERE wl.owner_id = ? AND wl.is_active = TRUE";
        try (Connection conn = Database.getConnection()) {
            if (!areFriends(conn, userId, friendUserId)) {
                return "NOT_FRIEND";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, friendUserId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return "NONE";
                    }
                    return "OK|" + friendUserId + "|" + escape(rs.getString("display_name"))
                            + "|" + escape(rs.getString("title"));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load friend wish list: " + e.getMessage(), e);
        }
    }

    public String friendItems(long userId, long friendUserId) {
        if (friendUserId <= 0 || friendUserId == userId) {
            return "INVALID_INPUT";
        }
        String sql = "SELECT wi.wish_item_id, wi.item_id, c.name, c.category, wi.target_price, "
                + "p.raised, p.remaining, "
                + "(SELECT COALESCE(SUM(co.amount), 0) FROM contribution co "
                + "WHERE co.wish_item_id = wi.wish_item_id AND co.contributor_id = ? "
                + "AND co.status = 'ACTIVE') AS mine "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item c ON c.item_id = wi.item_id "
                + "JOIN wish_item_progress p ON p.wish_item_id = wi.wish_item_id "
                + "WHERE wl.owner_id = ? AND wl.is_active = TRUE AND wi.status IN ('ACTIVE', 'COMPLETED') " + "ORDER BY wi.wish_item_id";
        try (Connection conn = Database.getConnection()) {
            if (!areFriends(conn, userId, friendUserId)) {
                return "NOT_FRIEND";
            }
            StringBuilder result = new StringBuilder();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, userId);
                ps.setLong(2, friendUserId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        if (result.length() > 0) {
                            result.append(';');
                        }
                        result.append(rs.getLong("wish_item_id")).append('|')
                                .append(rs.getLong("item_id")).append('|')
                                .append(escape(rs.getString("name"))).append('|')
                                .append(escape(rs.getString("category"))).append('|')
                                .append(rs.getBigDecimal("target_price").toPlainString()).append('|')
                                .append(rs.getBigDecimal("raised").toPlainString()).append('|')
                                .append(rs.getBigDecimal("remaining").toPlainString()).append('|')
                                .append(rs.getBigDecimal("mine").toPlainString());
                    }
                }
            }
            return result.length() == 0 ? "EMPTY" : "OK|" + result;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load friend wish items: " + e.getMessage(), e);
        }
    }

    private long activeListId(Connection conn, long ownerId) throws SQLException {
        String sql = "SELECT wish_list_id FROM wish_list WHERE owner_id = ? AND is_active = TRUE";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        }
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", " ").replace(";", " ")
                .replace("\r", " ").replace("\n", " ").trim();
    }
}
