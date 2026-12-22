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
    private static final String INSERT_USER_SQL =
            "INSERT INTO user_app (email, password, display_name, birthdate) VALUES (?, ?, ?, ?)";
    public String register(String displayName, String email, String password, LocalDate birthdate) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        String normalizedName = displayName == null ? "" : displayName.trim();
        if (normalizedName.isEmpty() || normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            if (emailExists(conn, normalizedEmail)) {
                return "EMAIL_EXISTS";
            }
            insertUser(conn, normalizedEmail, password, normalizedName, birthdate);
            return "OK";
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
    private void insertUser(Connection conn, String email, String password, String displayName, LocalDate birthdate)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_USER_SQL)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, displayName);
            if (birthdate != null) {
                ps.setDate(4, Date.valueOf(birthdate));
            } else {
                ps.setNull(4, Types.DATE);
            }
            ps.executeUpdate();
        }
    }
}
