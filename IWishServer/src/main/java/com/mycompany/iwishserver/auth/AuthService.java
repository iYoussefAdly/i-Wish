/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.auth;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.Locale;
import com.mycompany.iwishserver.db.Database;
/**
 *
 * @author youssef adly
 */
public class AuthService {
    private static final String CHECK_EMAIL_SQL =
            "SELECT 1 FROM user_app WHERE email = ? LIMIT 1";
    private static final String FIND_AVATAR_BY_NAME_SQL =
            "SELECT avatar_id, name, image FROM avatar WHERE LOWER(name) = LOWER(?) LIMIT 1";
    private static final String FIND_DEFAULT_AVATAR_SQL =
            "SELECT avatar_id, name, image FROM avatar ORDER BY avatar_id LIMIT 1";
    private static final String INSERT_USER_SQL =
            "INSERT INTO user_app (email, password, display_name, birthdate, avatar_id) VALUES (?, ?, ?, ?, ?)";
    private static final String LOGIN_SQL =
            "SELECT u.user_id, u.display_name, u.password, a.avatar_id, a.name AS avatar_name, a.image AS avatar_image "
            + "FROM user_app u "
            + "LEFT JOIN avatar a ON u.avatar_id = a.avatar_id "
            + "WHERE u.email = ? AND u.is_active = TRUE LIMIT 1";

    public String register(String displayName, String email, String password, LocalDate birthdate, String avatarName) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        String normalizedName = displayName == null ? "" : displayName.trim();
        if (normalizedName.isEmpty() || normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            if (emailExists(conn, normalizedEmail)) {
                return "EMAIL_EXISTS";
            }
            AvatarRow avatar = resolveAvatar(conn, avatarName);
            if (avatar == null) {
                return "DB_ERROR";
            }
            long userId = insertUser(conn, normalizedEmail, password, normalizedName, birthdate, avatar.avatarId);
            return formatOkResponse(userId, normalizedName, avatar.avatarId, avatar.name, avatar.image);
        } catch (SQLException ex) {
            return "DB_ERROR";
        }
    }

    public String login(String email, String password) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        if (normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(LOGIN_SQL)) {
            ps.setString(1, normalizedEmail);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return "INVALID_CREDENTIALS";
                }
                String storedPassword = rs.getString("password");
                if (!password.equals(storedPassword)) {
                    return "INVALID_CREDENTIALS";
                }
                long userId = rs.getLong("user_id");
                String displayName = rs.getString("display_name");
                long avatarId = rs.getLong("avatar_id");
                String avatarName = rs.getString("avatar_name");
                String avatarImage = rs.getString("avatar_image");
                return formatOkResponse(userId, displayName, avatarId, avatarName, avatarImage);
            }
        } catch (SQLException ex) {
            return "DB_ERROR";
        }
    }

    private String formatOkResponse(long userId, String displayName, long avatarId, String avatarName, String avatarImage) {
        return "OK|"
                + userId + "|"
                + (displayName == null ? "" : displayName) + "|"
                + avatarId + "|"
                + (avatarName == null ? "" : avatarName) + "|"
                + (avatarImage == null ? "" : avatarImage);
    }

    private AvatarRow resolveAvatar(Connection conn, String avatarName) throws SQLException {
        if (avatarName != null && !avatarName.isBlank()) {
            try (PreparedStatement ps = conn.prepareStatement(FIND_AVATAR_BY_NAME_SQL)) {
                ps.setString(1, avatarName.trim());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new AvatarRow(
                                rs.getLong("avatar_id"),
                                rs.getString("name"),
                                rs.getString("image"));
                    }
                }
            }
        }
        try (PreparedStatement ps = conn.prepareStatement(FIND_DEFAULT_AVATAR_SQL);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new AvatarRow(
                        rs.getLong("avatar_id"),
                        rs.getString("name"),
                        rs.getString("image"));
            }
        }
        return null;
    }

    private boolean emailExists(Connection conn, String email) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(CHECK_EMAIL_SQL)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private long insertUser(Connection conn, String email, String password, String displayName, LocalDate birthdate, long avatarId)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_USER_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, displayName);
            if (birthdate != null) {
                ps.setDate(4, Date.valueOf(birthdate));
            } else {
                ps.setNull(4, Types.DATE);
            }
            ps.setLong(5, avatarId);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getLong(1) : 0L;
            }
        }
    }

    private record AvatarRow(long avatarId, String name, String image) {
    }
}
