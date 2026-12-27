package com.mycompany.iwishserver.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CatalogService {

    private static final String SELECT_COLUMNS
            = "SELECT item_id, name, description, category, price, image FROM catalog_item";

    private List<CatalogItemDto> query(String sql, Object... params) {
        List<CatalogItemDto> items = new ArrayList<>();
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(new CatalogItemDto(
                            rs.getLong("item_id"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("category"),
                            rs.getBigDecimal("price"),
                            rs.getString("image")));
                }
            }
            return items;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load catalog: " + e.getMessage(), e);
        }
    }

    public List<CatalogItemDto> findAll() {
        return query(SELECT_COLUMNS + " ORDER BY item_id");
    }
    
        public List<CatalogItemDto> search(String text) {
        String like = "%" + (text == null ? "" : text.trim()) + "%";
        String sql = SELECT_COLUMNS
                + " WHERE name LIKE ? OR category LIKE ?"
                + " ORDER BY item_id";
        return query(sql, like, like);
    }

    public String list() {
        return "";
    }

    public String get(long itemId) {
        return "";
    }

        public CatalogItemDto add(String name, String description, String category, String price, String image) {
        String sql = "INSERT INTO catalog_item (name, description, category, price, image) VALUES (?, ?, ?, ?, ?)";
        BigDecimal amount = new BigDecimal(price.trim());
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        String cleanName = name.trim();
        String cleanDesc = description == null || description.isBlank() ? null : description.trim();
        String cleanCat = category == null || category.isBlank() ? null : category.trim();
        String cleanImage = image == null || image.isBlank() ? null : image.trim();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cleanName);
            ps.setString(2, cleanDesc);
            ps.setString(3, cleanCat);
            ps.setBigDecimal(4, amount);
            ps.setString(5, cleanImage);
            ps.executeUpdate();

            long id;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                id = keys.next() ? keys.getLong(1) : 0L;
            }
            return new CatalogItemDto(id, cleanName, cleanDesc, cleanCat, amount, cleanImage);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not add catalog item: " + e.getMessage(), e);
        }
    }

    public void update(long itemId, String name, String description, String category, String price, String image) {
    }

    public void setHidden(long itemId, boolean hidden) {
        String sql = "UPDATE catalog_item SET is_hidden = ? WHERE item_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, hidden);
            ps.setLong(2, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not change visibility: " + e.getMessage(), e);
        }
    }

    public Set<Long> hiddenIds() {
        Set<Long> ids = new HashSet<>();
        String sql = "SELECT item_id FROM catalog_item WHERE is_hidden = TRUE";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getLong("item_id"));
            }
            return ids;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load hidden ids: " + e.getMessage(), e);
        }
    }

    public void delete(long itemId) {
        String sql = "DELETE FROM catalog_item WHERE item_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete catalog item: " + e.getMessage(), e);
        }
        
        
    }
    
        public List<CatalogItemDto> findVisible(String text) {
        String like = "%" + (text == null ? "" : text.trim()) + "%";
        String sql = SELECT_COLUMNS
                + " WHERE is_hidden = FALSE AND (name LIKE ? OR category LIKE ?)"
                + " ORDER BY item_id";
        return query(sql, like, like);
    }

}
