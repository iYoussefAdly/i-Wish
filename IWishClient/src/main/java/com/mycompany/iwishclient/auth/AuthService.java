package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.time.LocalDate;

import com.mycompany.iwishclient.network.ServerConnection;
public class AuthService {
    public String register(String displayName, String email, String password, LocalDate birthdate, String avatar) {
        String birthdateText = birthdate == null ? "" : birthdate.toString();
        String request = "AUTH_REGISTER|" + displayName + "|" + email + "|" + password + "|" + birthdateText;
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(request);
            String response = connection.readLine();
            if ("OK".equals(response)) {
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
}