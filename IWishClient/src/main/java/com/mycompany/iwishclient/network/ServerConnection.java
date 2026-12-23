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

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5005;

    private final Socket socket;
    private final BufferedReader in;
    private final BufferedWriter out;
    private Thread readerThread;

    public ServerConnection() throws IOException {
        socket = new Socket();
        socket.connect(new InetSocketAddress(HOST, PORT), 2000);
        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
    }

    public void sendLine(String line) throws IOException {
        out.write(line);
        out.newLine();
        out.flush();
    }

    public String readLine() throws IOException {
        return in.readLine();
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
