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

    public static Avatar avatarFor(long avatarId, String avatarName, String avatarImage) {
        String name = (avatarName == null || avatarName.isBlank()) ? "fox" : avatarName.trim();
        String imagePath;
        if (avatarImage == null || avatarImage.isBlank()) {
            imagePath = "/com/mycompany/iwishclient/images/avatars/avatar-" + name + ".png";
        } else if (avatarImage.startsWith("/")) {
            imagePath = avatarImage;
        } else {
            imagePath = "/com/mycompany/iwishclient/images/avatars/" + avatarImage;
        }
        return new Avatar(avatarId, name, imagePath);
    }
}
