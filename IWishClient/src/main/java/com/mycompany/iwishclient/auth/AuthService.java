package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.time.LocalDate;

import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.network.ServerConnection;

public class AuthService {

    private static User currentUser;

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void clearSession() {
        currentUser = null;
    }

    public String register(String displayName, String email, String password, LocalDate birthdate, String avatar) {
        String birthdateText = birthdate == null ? "" : birthdate.toString();
        String avatarName = (avatar == null || avatar.isBlank()) ? "fox" : avatar.trim();
        String request = "AUTH_REGISTER|" + displayName + "|" + email + "|" + password + "|" + birthdateText + "|" + avatarName;
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(request);
            String response = connection.readLine();
            if ("OK".equals(response) || (response != null && response.startsWith("OK|"))) {
                currentUser = parseUserResponse(response, displayName, avatarName);
                return "OK";
            }
            if ("EMAIL_EXISTS".equals(response)) {
                return "This email already has an account. Sign in instead.";
            }
            if ("INVALID_INPUT".equals(response)) {
                return "Please check your registration details.";
            }
            return "Server error. Please try again.";
        } catch (IOException ex) {
            return "Cannot connect to server. Please try again.";
        }
    }

    public String login(String email, String password) {
        String request = "AUTH_LOGIN|" + email + "|" + password;
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(request);
            String response = connection.readLine();
            if ("OK".equals(response) || (response != null && response.startsWith("OK|"))) {
                currentUser = parseUserResponse(response, email, "gift");
                return "OK";
            }
            if ("INVALID_CREDENTIALS".equals(response)) {
                return "Invalid email or password.";
            }
            if ("INVALID_INPUT".equals(response)) {
                return "Please enter your email and password.";
            }
            return "Server error. Please try again.";
        } catch (IOException ex) {
            return "Cannot connect to server. Please try again.";
        }
    }

    private User parseUserResponse(String response, String fallbackDisplayName, String fallbackAvatarName) {
        if (response == null || !response.startsWith("OK|")) {
            return new User(0L, fallbackDisplayName, new Avatar(0L, fallbackAvatarName, null));
        }
        String[] parts = response.split("\\|", -1);
        long userId = parts.length > 1 ? parseLongOrDefault(parts[1], 0L) : 0L;
        String displayName = (parts.length > 2 && !parts[2].isBlank()) ? parts[2] : fallbackDisplayName;
        long avatarId = parts.length > 3 ? parseLongOrDefault(parts[3], 0L) : 0L;
        String avatarName = (parts.length > 4 && !parts[4].isBlank()) ? parts[4] : fallbackAvatarName;
        String avatarImage = (parts.length > 5 && !parts[5].isBlank()) ? parts[5] : null;
        return new User(userId, displayName, new Avatar(avatarId, avatarName, avatarImage));
    }

    private long parseLongOrDefault(String value, long fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }
}