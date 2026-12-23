package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.time.LocalDate;

import com.mycompany.common.model.User;
import com.mycompany.iwishclient.network.ServerConnection;

public class AuthService {

    public String register(String displayName, String email, String password, LocalDate birthdate, String avatar) {
        String birthdateText = birthdate == null ? "" : birthdate.toString();
        String avatarText = (avatar == null || avatar.isBlank()) ? "fox" : avatar.trim();
        String request = "AUTH_REGISTER|" + displayName + "|" + email + "|" + password + "|" + birthdateText + "|" + avatarText;
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(request);
            String response = connection.readLine();
            if (response != null && response.startsWith("OK|")) {
                storeUserFromResponse(response);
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
            if (response != null && response.startsWith("OK|")) {
                storeUserFromResponse(response);
                return "OK";
            }
            if ("INVALID_CREDENTIALS".equals(response)) {
                return "Incorrect email or password.";
            }
            if ("INVALID_INPUT".equals(response)) {
                return "Please enter your email and password.";
            }
            if ("ACCOUNT_DISABLED".equals(response)) {
                return "This account is disabled.";
            }
            return "Server error. Please try again.";
        } catch (IOException ex) {
            return "Cannot connect to server. Please try again.";
        }
    }

    private void storeUserFromResponse(String response) {
        String[] parts = response.split("\\|", -1);
        long userId = Long.parseLong(parts[1]);
        String displayName = parts[2];
        String avatarName = parts.length > 3 ? parts[3] : "fox";
        Session.setCurrentUser(new User(userId, displayName, Session.avatarForName(avatarName)));
    }
}