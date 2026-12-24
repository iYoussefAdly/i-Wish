/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.auth;
import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.network.ServerConnection;
import java.util.Locale;

/**
 *
 * @author youssef adly
 */
public class Session {
    private static ServerConnection serverConnection;
    private static User currentUser;

    private Session() {
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }
    
      public static ServerConnection getServerConnection() {
        return serverConnection;
    }
      
       public static void setServerConnection(ServerConnection connection) {
        if (serverConnection != null && serverConnection != connection) {
            try {
                serverConnection.close();
            } catch (Exception ignored) {
            }
        }
        serverConnection = connection;
    }

    public static void clear() {
        currentUser = null;
         if (serverConnection != null) {
            try {
                serverConnection.close();
            } catch (Exception ignored) {
            }
            serverConnection = null;
        }
    }

    public static Avatar avatarFor(long avatarId, String avatarName, String avatarImage) {
        String name = (avatarName == null || avatarName.isBlank())
                ? "fox"
                : avatarName.trim().toLowerCase(Locale.ROOT);
        String imagePath = resolveAvatarPath(name, avatarImage);
        return new Avatar(avatarId, name, imagePath);
    }

    private static String resolveAvatarPath(String normalizedName, String avatarImage) {
        if (avatarImage != null && !avatarImage.isBlank()) {
            String trimmed = avatarImage.trim();
            String[] candidates = trimmed.startsWith("/")
                    ? new String[] { trimmed, "/com/mycompany/iwishclient" + trimmed }
                    : new String[] {
                        "/com/mycompany/iwishclient/images/avatars/" + trimmed,
                        "/com/mycompany/iwishclient/" + trimmed
                    };
            for (String candidate : candidates) {
                if (!candidate.toLowerCase(Locale.ROOT).endsWith(".svg")
                        && App.class.getResource(candidate) != null) {
                    return candidate;
                }
            }
        }
        String byName = "/com/mycompany/iwishclient/images/avatars/avatar-" + normalizedName + ".png";
        if (App.class.getResource(byName) != null) {
            return byName;
        }
        return "/com/mycompany/iwishclient/images/avatars/avatar-gift.png";
    }
}
