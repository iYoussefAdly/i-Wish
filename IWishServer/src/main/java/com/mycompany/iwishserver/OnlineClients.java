package com.mycompany.iwishserver;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public final class OnlineClients {

    private static final ConcurrentHashMap<Long, ClientHandler> ONLINE = new ConcurrentHashMap<>();

    private OnlineClients() {
    }

    public static void register(long userId, ClientHandler handler) {
        if (userId > 0 && handler != null) {
            ONLINE.put(userId, handler);
        }
    }

    public static void unregister(long userId, ClientHandler handler) {
        if (userId > 0 && handler != null) {
            ONLINE.remove(userId, handler);
        }
    }

    public static boolean isOnline(long userId) {
        return userId > 0 && ONLINE.containsKey(userId);
    }

    public static boolean sendToUser(long userId, String line) {
        if (userId <= 0 || line == null) {
            return false;
        }
        ClientHandler handler = ONLINE.get(userId);
        if (handler == null) {
            return false;
        }
        try {
            handler.sendLine(line);
            return true;
        } catch (IOException ex) {
            ONLINE.remove(userId, handler);
            return false;
        }
    }
}
