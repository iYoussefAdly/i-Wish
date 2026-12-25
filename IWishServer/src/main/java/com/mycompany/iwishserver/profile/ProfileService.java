package com.mycompany.iwishserver.profile;

import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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

    private record AvatarRow(long id, String name, String image) {
    }

    private static final String FIND_AVATAR_SQL
            = "SELECT avatar_id, name, image FROM avatar WHERE LOWER(name) = ? LIMIT 1";
    private static final String UPDATE_AVATAR_SQL
            = "UPDATE user_app SET avatar_id = ? WHERE user_id = ?";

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
