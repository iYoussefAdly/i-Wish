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

    private static final String CHECK_EMAIL_SQL
            = "SELECT 1 FROM user_app WHERE email = ? LIMIT 1";
    private static final String INSERT_USER_SQL
            = "INSERT INTO user_app (email, password, display_name, birthdate, avatar) VALUES (?, ?, ?, ?, ?)";
    private static final String LOGIN_SQL
            = "SELECT user_id, password, display_name, avatar, is_active FROM user_app WHERE email = ? LIMIT 1";

    public String register(String displayName, String email, String password, LocalDate birthdate, String avatar) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        String normalizedName = displayName == null ? "" : displayName.trim();
        String normalizedAvatar = (avatar == null || avatar.isBlank()) ? "fox" : avatar.trim().toLowerCase(Locale.ROOT);
        if (normalizedName.isEmpty() || normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            if (emailExists(conn, normalizedEmail)) {
                return "EMAIL_EXISTS";
            }
            long userId = insertUser(conn, normalizedEmail, password, normalizedName, birthdate, normalizedAvatar);
            return "OK|" + userId + "|" + normalizedName + "|" + normalizedAvatar;
        } catch (SQLException ex) {
            return "DB_ERROR";
        }
    }

    public String login(String email, String password) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        if (normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(LOGIN_SQL)) {
            ps.setString(1, normalizedEmail);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return "INVALID_CREDENTIALS";
                }
                String storedPassword = rs.getString("password");
                if (!password.equals(storedPassword)) {
                    return "INVALID_CREDENTIALS";
                }
                if (!rs.getBoolean("is_active")) {
                    return "ACCOUNT_DISABLED";
                }
                long userId = rs.getLong("user_id");
                String displayName = rs.getString("display_name");
                String avatar = rs.getString("avatar");
                if (avatar == null || avatar.isBlank()) {
                    avatar = "fox";
                }
                return "OK|" + userId + "|" + displayName + "|" + avatar;
            }
        } catch (SQLException ex) {
            return "DB_ERROR";
        }
    }

    private boolean emailExists(Connection conn, String email) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(CHECK_EMAIL_SQL)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private long insertUser(Connection conn, String email, String password, String displayName, LocalDate birthdate, String avatar)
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
            ps.setString(5, avatar);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
            throw new SQLException("Creating user failed, no ID obtained.");
        }
    }
}
