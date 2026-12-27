package com.mycompany.iwishserver;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import com.mycompany.iwishserver.auth.AuthActions;
import com.mycompany.iwishserver.auth.AuthHandler;
import com.mycompany.iwishserver.friend.FriendHandler;
import com.mycompany.iwishserver.contribution.ContributionHandler;
import com.mycompany.iwishserver.catalog.CatalogHandler;
import com.mycompany.iwishserver.chat.ChatHandler;
import com.mycompany.iwishserver.chat.GiftChatHandler;
import com.mycompany.iwishserver.notification.NotificationHandler;
import com.mycompany.iwishserver.profile.ProfileHandler;
import com.mycompany.iwishserver.wishlist.WishListHandler;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final Consumer<String> logger;
    private final Consumer<String> onConnect;
    private final Consumer<String> onDisconnect;
    private final Set<Socket> activeClients;
    private final List<RequestHandler> handlers = List.of(
            new AuthHandler(), new FriendHandler(), new ContributionHandler(),
            new WishListHandler(), new CatalogHandler(), new NotificationHandler(),
            new ChatHandler(), new ProfileHandler(), new GiftChatHandler());
    private BufferedWriter out;
    private long userId;

    public void sendLine(String line) throws IOException {
        BufferedWriter writer = out;
        if (writer != null) {
            synchronized (writer) {
                writer.write(line);
                writer.newLine();
                writer.flush();
            }
        }
    }

    @FunctionalInterface
    public interface LoginListener {

        void onLogin(String clientAddress, String displayName, String avatarImage);
    }

    private final LoginListener onLogin;

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients) {
        this(clientSocket, logger, activeClients, null, null, null);
    }

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients,
            Consumer<String> onConnect, Consumer<String> onDisconnect) {
        this(clientSocket, logger, activeClients, onConnect, onDisconnect, null);
    }

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients,
            Consumer<String> onConnect, Consumer<String> onDisconnect, LoginListener onLogin) {
        this.clientSocket = clientSocket;
        this.logger = logger;
        this.activeClients = activeClients;
        this.onConnect = onConnect;
        this.onDisconnect = onDisconnect;
        this.onLogin = onLogin;
    }

    @Override
    public void run() {
        String clientAddress = clientSocket.getInetAddress().getHostAddress() + ":" + clientSocket.getPort();
        if (onConnect != null) {
            onConnect.accept(clientAddress);
        }
        try (Socket socket = clientSocket; BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)); BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {

            this.out = out;
            boolean listening = false;
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    if (line.startsWith("SUBSCRIBE|")) {
                        this.userId = Long.parseLong(line.split("\\|")[1]);
                        OnlineClients.register(this.userId, this);
                        Notifier.subscribe(this.userId, out);
                        listening = true;
                        Notifier.broadcast("FRIENDS_CHANGED");
                        continue;
                    }
                    if (line.startsWith("AUTH_LOGOUT|")) {
                        if (logger != null) {
                            logger.accept(line.split("\\|", 2)[1] + " signed out");
                        }
                        continue;
                    }
                    String action = line.split("\\|", 2)[0].trim();
                    String response = dispatch(line);
                    notifyLogin(action, response, clientAddress);
                    sendLine(response);
                    if (changedWishList(action, response)) {
                        Notifier.broadcast("WISHLIST_CHANGED");
                    }
                }
            } finally {
                Notifier.unsubscribe(out);
                if (listening) {
                    Notifier.broadcast("FRIENDS_CHANGED");
                }
            }
        } catch (IOException e) {
            // Connection closed or reset
        } finally {
            OnlineClients.unregister(userId, this);
            if (activeClients != null) {
                activeClients.remove(clientSocket);
            }
            if (onDisconnect != null) {
                onDisconnect.accept(clientAddress);
            }
        }
    }

    private void notifyLogin(String action, String response, String clientAddress) {
        if (response == null) {
            return;
        }
        if (!AuthActions.AUTH_LOGIN.equals(action) && !AuthActions.AUTH_REGISTER.equals(action)) {
            return;
        }
        String[] parts = response.split("\\|", -1);
        if (parts.length >= 3 && "OK".equals(parts[0])) {
            try {
                this.userId = Long.parseLong(parts[1]);
                OnlineClients.register(this.userId, this);
            } catch (NumberFormatException ignored) {
            }
            if (onLogin != null) {
                String displayName = parts[2];
                String avatarImage = parts.length > 5 ? parts[5] : "";
                onLogin.onLogin(clientAddress, displayName, avatarImage);
            }
        }
    }

    private boolean changedWishList(String action, String response) {
        switch (action) {
            case "WISH_LIST_SAVE":
            case "WISH_LIST_DELETE":
            case "WISH_ITEM_ADD":
                return response.startsWith("OK");
            case "WISH_ITEM_REMOVE":
            case "CONTRIBUTION_ADD":
                return response.contains("\"ok\":true");
            default:
                return false;
        }
    }

    private String dispatch(String line) {
        String[] parts = line.split("\\|", 2);
        String action = parts[0].trim();
        String payload = parts.length > 1 ? parts[1] : "";
        long userId = 0L;

        if (!action.startsWith("AUTH_")) {
            String[] rest = payload.split("\\|", 2);
            try {
                userId = Long.parseLong(rest[0]);

            } catch (Exception e) {
                return "INVALID_INPUT";
            }
            payload = rest.length > 1 ? rest[1] : "";
        }

        for (RequestHandler handler : handlers) {
            if (handler.supports(action)) {
                return handler.handle(userId, action, payload);
            }
        }
        return "UNKNOWN_ACTION:" + action;
    }
}
