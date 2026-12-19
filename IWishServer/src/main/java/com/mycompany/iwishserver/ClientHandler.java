package com.mycompany.iwishserver;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Handles a single accepted client Socket connection on its own thread.
 */
public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final Consumer<String> logger;
    private final Set<Socket> activeClients;

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients) {
        this.clientSocket = clientSocket;
        this.logger = logger;
        this.activeClients = activeClients;
    }

    @Override
    public void run() {
        String clientAddress = clientSocket.getInetAddress().getHostAddress() + ":" + clientSocket.getPort();
        logger.accept("Client connected: " + clientAddress);

        try (Socket socket = clientSocket;
             InputStream in = socket.getInputStream()) {
            while (in.read() != -1) {
                // Keep connection open until the client disconnects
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
}
