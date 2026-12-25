package com.mycompany.iwishserver;

import com.mycompany.iwishserver.db.Database;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;


public class TcpServer {

    public static final int PORT = 5005;

    private final int port;
    private final Consumer<String> logger;
    private final Consumer<String> onConnect;
    private final Consumer<String> onDisconnect;
    private final ClientHandler.LoginListener onLogin;
    private final Set<Socket> activeClients = Collections.synchronizedSet(new HashSet<>());

    private ServerSocket serverSocket;
    private Thread acceptThread;
    private volatile boolean running;

    public TcpServer() {
        this(PORT, null, null, null, null);
    }

    public TcpServer(int port, Consumer<String> logger) {
        this(port, logger, null, null, null);
    }

    public TcpServer(int port, Consumer<String> logger, Consumer<String> onConnect, Consumer<String> onDisconnect) {
        this(port, logger, onConnect, onDisconnect, null);
    }

    public TcpServer(int port, Consumer<String> logger, Consumer<String> onConnect, Consumer<String> onDisconnect,
             ClientHandler.LoginListener onLogin) {
        this.port = port;
        this.logger = logger;
        this.onConnect = onConnect;
        this.onDisconnect = onDisconnect;
        this.onLogin = onLogin;
    }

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

                ClientHandler handler = new ClientHandler(clientSocket, this::log, activeClients, onConnect, onDisconnect, onLogin);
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


    public static void main(String[] args) {
        TcpServer server = new TcpServer();
        try {
            Database.start();
            server.start();
            System.out.println("Press Enter to stop the server...");
            System.in.read();
        } catch (Exception e) {
            System.err.println("Failed to start server: " + e.getMessage());
        } finally {
            server.stop();
            Database.stop();
        }
    }
}
