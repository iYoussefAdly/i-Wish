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

import com.mycompany.iwishserver.auth.AuthHandler;
import com.mycompany.iwishserver.friend.FriendHandler;
import com.mycompany.iwishserver.contribution.ContributionHandler;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final Consumer<String> logger;
    private final Set<Socket> activeClients;
    private final List<RequestHandler> handlers = List.of(new AuthHandler(), new FriendHandler(), new ContributionHandler());

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients) {
        this.clientSocket = clientSocket;
        this.logger = logger;
        this.activeClients = activeClients;
    }

    @Override
    public void run() {
        String clientAddress = clientSocket.getInetAddress().getHostAddress() + ":" + clientSocket.getPort();
        logger.accept("Client connected: " + clientAddress);

        try (Socket socket = clientSocket; BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)); BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {

            String line;
            while ((line = in.readLine()) != null) {
                String response = dispatch(line);
                out.write(response);
                out.newLine();
                out.flush();
            }
        } catch (IOException e) {
            // Connection closed or reset
        } finally {
            if (activeClients != null) {
                activeClients.remove(clientSocket);
            }
            logger.accept("Client disconnected: " + clientAddress);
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
