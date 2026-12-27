package com.mycompany.iwishserver.profile;

import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Locale;

public class ProfileService {

    public record ProfileResult(
            boolean ok,
            String errorCode,
            String message,
            long avatarId,
            String avatarName,
            String avatarImage) {

        static ProfileResult ok(long avatarId, String avatarName, String avatarImage) {
            return new ProfileResult(true, null, null, avatarId, avatarName, avatarImage);
        }

        static ProfileResult error(String errorCode, String message) {
            return new ProfileResult(false, errorCode, message, 0L, null, null);
        }
    }

    public record ProfileInfoResult(
            boolean ok,
            String errorCode,
            String message,
            String displayName,
            String email,
            String birthdate) {

        static ProfileInfoResult ok(String displayName, String email, String birthdate) {
            return new ProfileInfoResult(true, null, null, displayName, email, birthdate);
        }

        static ProfileInfoResult error(String errorCode, String message) {
            return new ProfileInfoResult(false, errorCode, message, null, null, null);
        }
    }

    public record BirthdateUpdateResult(boolean ok, String errorCode, String message, String birthdate) {

        static BirthdateUpdateResult ok(String birthdate) {
            return new BirthdateUpdateResult(true, null, null, birthdate);
        }

        static BirthdateUpdateResult error(String errorCode, String message) {
            return new BirthdateUpdateResult(false, errorCode, message, null);
        }
    }

    private record AvatarRow(long id, String name, String image) {
    }

    private static final String FIND_AVATAR_SQL
            = "SELECT avatar_id, name, image FROM avatar WHERE LOWER(name) = ? LIMIT 1";
    private static final String UPDATE_AVATAR_SQL
            = "UPDATE user_app SET avatar_id = ? WHERE user_id = ?";
    private static final String FIND_PROFILE_SQL
            = "SELECT display_name, email, birthdate FROM user_app WHERE user_id = ? LIMIT 1";
    private static final String UPDATE_BIRTHDATE_SQL
            = "UPDATE user_app SET birthdate = ? WHERE user_id = ?";

    public ProfileInfoResult getProfile(long userId) {
        if (userId <= 0) {
            return ProfileInfoResult.error("UNAUTHENTICATED", "Sign in first.");
        }
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_PROFILE_SQL)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return ProfileInfoResult.error("NOT_FOUND", "User account was not found.");
                }
                Date dob = rs.getDate("birthdate");
                return ProfileInfoResult.ok(
                        rs.getString("display_name"),
                        rs.getString("email"),
                        dob == null ? null : dob.toLocalDate().toString());
            }
        } catch (SQLException ex) {
            return ProfileInfoResult.error("INTERNAL", "Could not load profile. Please try again.");
        }
    }

    public BirthdateUpdateResult updateBirthdate(long userId, LocalDate birthdate) {
        if (userId <= 0) {
            return BirthdateUpdateResult.error("UNAUTHENTICATED", "Sign in first.");
        }
        if (birthdate == null || birthdate.isAfter(LocalDate.now())) {
            return BirthdateUpdateResult.error("VALIDATION", "Enter a valid date of birth.");
        }
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_BIRTHDATE_SQL)) {
            ps.setDate(1, Date.valueOf(birthdate));
            ps.setLong(2, userId);
            if (ps.executeUpdate() == 0) {
                return BirthdateUpdateResult.error("NOT_FOUND", "User account was not found.");
            }
            return BirthdateUpdateResult.ok(birthdate.toString());
        } catch (SQLException ex) {
            return BirthdateUpdateResult.error("INTERNAL", "Could not update date of birth. Please try again.");
        }
    }

    public ProfileResult updateAvatar(long userId, String avatarName) {
        if (userId <= 0) {
            return ProfileResult.error("UNAUTHENTICATED", "Sign in first.");
        }
        String normalized = avatarName == null ? "" : avatarName.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty() || !normalized.matches("[a-z]+")) {
            return ProfileResult.error("VALIDATION", "Choose an avatar.");
        }
        try (Connection conn = Database.getConnection()) {
            AvatarRow avatar = findAvatar(conn, normalized);
            if (avatar == null) {
                return ProfileResult.error("NOT_FOUND", "That avatar does not exist.");
            }
            try (PreparedStatement ps = conn.prepareStatement(UPDATE_AVATAR_SQL)) {
                ps.setLong(1, avatar.id());
                ps.setLong(2, userId);
                if (ps.executeUpdate() == 0) {
                    return ProfileResult.error("NOT_FOUND", "User account was not found.");
                }
            }
            return ProfileResult.ok(avatar.id(), avatar.name(), avatar.image());
        } catch (SQLException ex) {
            return ProfileResult.error("INTERNAL", "Could not update avatar. Please try again.");
        }
    }

    private AvatarRow findAvatar(Connection conn, String avatarName) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(FIND_AVATAR_SQL)) {
            ps.setString(1, avatarName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new AvatarRow(
                            rs.getLong("avatar_id"),
                            rs.getString("name"),
                            rs.getString("image"));
                }
            }
        }
        return null;
    }
}
