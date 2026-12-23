/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.auth;

import com.mycompany.iwishserver.RequestHandler;
import java.time.LocalDate;

/**
 *
 * @author youssef adly
 */
public class AuthHandler implements RequestHandler {
    private final AuthService service = new AuthService();
    @Override
    public boolean supports(String action) {
        return AuthActions.AUTH_REGISTER.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if(!AuthActions.AUTH_REGISTER.equals(action)){
        return "Unknown Action" + action;
        }
        String[] parts = payload == null ? new String[0] : payload.split("\\|", -1);
        if (parts.length < 3) {
            return "INVALID_INPUT";
        }
        String displayName = parts[0];
        String email = parts[1];
        String password = parts[2];
        LocalDate birthdate = (parts.length > 3 && !parts[3].isBlank())
                ? LocalDate.parse(parts[3].trim())
                : null;
        String avatar = (parts.length > 4 && !parts[4].isBlank()) ? parts[4].trim() : "fox";
        return service.register(displayName, email, password, birthdate, avatar);
    }
    
}
