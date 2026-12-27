package com.mycompany.iwishclient.network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author ranamustafa
 */
public class ServerConnection implements AutoCloseable {

    private static final String DEFAULT_HOST = "127.0.0.1";
    private static final int DEFAULT_PORT = 5005;

    private final Socket socket;
    private final BufferedReader in;
    private final BufferedWriter out;
    private Thread readerThread;

    public ServerConnection() throws IOException {
        this(resolveHost(), resolvePort());
    }

    public ServerConnection(String host, int port) throws IOException {
        String targetHost = (host == null || host.isBlank()) ? DEFAULT_HOST : host.trim();
        int targetPort = (port >= 1 && port <= 65535) ? port : DEFAULT_PORT;
        socket = new Socket();
        socket.connect(new InetSocketAddress(targetHost, targetPort), 2000);
        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
    }

    private static String resolveHost() {
        String value = System.getProperty("iwish.host");
        if (value == null || value.isBlank()) {
            value = System.getenv("IWISH_HOST");
        }
        return (value == null || value.isBlank()) ? DEFAULT_HOST : value.trim();
    }

    private static int resolvePort() {
        String value = System.getProperty("iwish.port");
        if (value == null || value.isBlank()) {
            value = System.getenv("IWISH_PORT");
        }
        if (value == null || value.isBlank()) {
            return DEFAULT_PORT;
        }
        try {
            int parsed = Integer.parseInt(value.trim());
            if (parsed >= 1 && parsed <= 65535) {
                return parsed;
            }
        } catch (NumberFormatException ignored) {
        }
        return DEFAULT_PORT;
    }

    public static String configuredHost() {
        return resolveHost();
    }

    public static int configuredPort() {
        return resolvePort();
    }

    public static String addressLabel() {
        return resolveHost() + " : " + resolvePort();
    }

    /**
     * Stores the server address for this run. New connections use it.
     *
     * @return true when the host and port are valid and were saved
     */
    public static boolean setConfiguredAddress(String host, int port) {
        String cleanHost = host == null ? "" : host.trim();
        if (cleanHost.isEmpty() || cleanHost.chars().anyMatch(Character::isWhitespace)) {
            return false;
        }
        if (port < 1 || port > 65535) {
            return false;
        }
        System.setProperty("iwish.host", cleanHost);
        System.setProperty("iwish.port", String.valueOf(port));
        return true;
    }

    public synchronized void sendLine(String line) throws IOException {
        out.write(line);
        out.newLine();
        out.flush();
    }

    public String readLine() throws IOException {
        return in.readLine();
    }

    public void setReadTimeout(int timeoutMillis) throws IOException {
        socket.setSoTimeout(timeoutMillis);
    }

    public boolean isConnected() {
        return socket.isConnected() && !socket.isClosed();
    }

    public void startListening(Consumer<String> onMessage) {
        readerThread = new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    onMessage.accept(line);
                }
            } catch (IOException e) {
                if (!socket.isClosed()) {
                    e.printStackTrace();
                }
            }
        }, "iwish-reader");
        readerThread.setDaemon(true);
        readerThread.start();
    }

    @Override
    public void close() throws IOException {
        socket.close();
    }
}
