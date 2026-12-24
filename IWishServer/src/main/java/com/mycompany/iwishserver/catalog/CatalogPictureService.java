package com.mycompany.iwishserver.catalog;

import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author MARINA
 */
public class CatalogPictureService {

    public static void save(long itemId, byte[] data) {
        String sql = "INSERT INTO catalog_picture (item_id, data) VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE data = VALUES(data)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.setBytes(2, data);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save picture: " + e.getMessage(), e);
        }
    }

    public static byte[] get(long itemId) {
        String sql = "SELECT data FROM catalog_picture WHERE item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getBytes("data") : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load picture: " + e.getMessage(), e);
        }
    }

    public static void delete(long itemId) {
        String sql = "DELETE FROM catalog_picture WHERE item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete picture: " + e.getMessage(), e);
        }
    }
    
}
