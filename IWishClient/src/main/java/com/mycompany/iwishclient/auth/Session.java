/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.auth;
import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;

/**
 *
 * @author youssef adly
 */
public class Session {
    private static User currentUser;

    private Session() {
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static void clear() {
        currentUser = null;
    }

    public static Avatar avatarForName(String avatarName) {
        String name = (avatarName == null || avatarName.isBlank()) ? "fox" : avatarName.trim();
        String imagePath = "/com/mycompany/iwishclient/images/avatars/avatar-" + name + ".png";
        return new Avatar(0L, name, imagePath);
    }
}
