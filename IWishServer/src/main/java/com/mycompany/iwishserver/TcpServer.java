package com.mycompany.iwishserver;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Basic TCP server using Java's ServerSocket on port 5005.
 */
public class TcpServer {

    public static final int PORT = 5005;

    private final int port;
    private final Consumer<String> logger;
    private final Set<Socket> activeClients = Collections.synchronizedSet(new HashSet<>());

    private ServerSocket serverSocket;
    private Thread acceptThread;
    private volatile boolean running;

    public TcpServer() {
        this(PORT, null);
    }

    public TcpServer(int port, Consumer<String> logger) {
        this.port = port;
        this.logger = logger;
    }

    /**
     * Starts the TCP server and begins listening for incoming client connections.
     */
    public synchronized void start() throws IOException {
        if (running) {
            return;
        }

        serverSocket = new ServerSocket(port);
        running = true;
        log("Server started on port " + port);

        acceptThread = new Thread(this::acceptConnections, "tcp-server-accept");
        acceptThread.setDaemon(true);
        acceptThread.start();
    }

    private void acceptConnections() {
        while (running) {
            try {
                Socket clientSocket = serverSocket.accept();
                activeClients.add(clientSocket);

                ClientHandler handler = new ClientHandler(clientSocket, this::log, activeClients);
                Thread clientThread = new Thread(handler, "client-" + clientSocket.getPort());
                clientThread.setDaemon(true);
                clientThread.start();
            } catch (SocketException e) {
                if (running) {
                    log("Server socket error: " + e.getMessage());
                }
            } catch (IOException e) {
                if (running) {
                    log("Error accepting client connection: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Stops the TCP server and closes all active sockets.
     */
    public synchronized void stop() {
        if (!running) {
            return;
        }

        running = false;

        if (serverSocket != null && !serverSocket.isClosed()) {
            try {
                serverSocket.close();
            } catch (IOException e) {
                log("Error closing server socket: " + e.getMessage());
            }
        }

        synchronized (activeClients) {
            for (Socket client : activeClients) {
                try {
                    client.close();
                } catch (IOException ignored) {
                }
            }
            activeClients.clear();
        }

        log("Server stopped");
    }

    public boolean isRunning() {
        return running;
    }

    private void log(String message) {
        System.out.println(message);
        if (logger != null) {
            logger.accept(message);
        }
    }

    /**
     * Simple console entry point to run the TCP server without the UI.
     */
    public static void main(String[] args) {
        TcpServer server = new TcpServer();
        try {
            server.start();
            System.out.println("Press Enter to stop the server...");
            System.in.read();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        } finally {
            server.stop();
        }
    }
}
