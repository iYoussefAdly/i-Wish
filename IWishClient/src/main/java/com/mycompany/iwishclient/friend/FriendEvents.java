/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author ranamustafa
 */
public final class FriendEvents {

    private static final int SILENCE_LIMIT = 15_000;
    private static final long RETRY_DELAY = 5_000;

    public static final IntegerProperty CHANGES = new SimpleIntegerProperty();
    public static final IntegerProperty CATALOG_CHANGES = new SimpleIntegerProperty();
    public static final IntegerProperty WISHLIST_CHANGES = new SimpleIntegerProperty();
    public static final StringProperty MESSAGE = new SimpleStringProperty();
    public static final IntegerProperty READS = new SimpleIntegerProperty();
    public static final StringProperty GIFT_MESSAGE = new SimpleStringProperty();
    public static final BooleanProperty ONLINE = new SimpleBooleanProperty(true);
    public static final IntegerProperty ATTEMPTS = new SimpleIntegerProperty();   // failed reconnects

    private static final Semaphore RETRY = new Semaphore(0);
    private static volatile Thread worker;
    private static volatile ServerConnection connection;

    public static void start() {
        if (worker != null && worker.isAlive()) {
            return;
        }
        User user = Session.getCurrentUser();
        if (user == null) {
            return;
        }
        long me = user.id();
        Thread t = new Thread(() -> listen(me), "iwish-events");
        t.setDaemon(true);
        worker = t;
        t.start();
    }

    public static void stop() {
        Thread t = worker;
        worker = null;
        closeQuietly(connection);
        connection = null;
        if (t != null) {
            t.interrupt();
        }
        RETRY.release();
        Platform.runLater(() -> ONLINE.set(true));
    }

    /**
     * Skips the wait before the next reconnect.
     */
    public static void retryNow() {
        RETRY.release();
    }

    private static void listen(long me) {
        boolean lost = false;
        while (Thread.currentThread() == worker && !Thread.currentThread().isInterrupted()) {
            ServerConnection server = null;
            try {
                server = new ServerConnection();
                connection = server;
                server.setReadTimeout(SILENCE_LIMIT);
                server.sendLine("SUBSCRIBE|" + me + "|");

                if (lost) {
                    ServerConnection requests = new ServerConnection();
                    lost = false;
                    Platform.runLater(() -> reconnected(me, requests));
                }

                while (Thread.currentThread() == worker && !Thread.currentThread().isInterrupted()) {
                    String line;
                    try {
                        line = server.readLine();
                    } catch (SocketTimeoutException timeout) {
                        // No incoming data for SILENCE_LIMIT; verify the server is still reachable.
                        try (ServerConnection probe = new ServerConnection()) {
                            continue;
                        }
                    }
                    if (line == null) {
                        break;
                    }
                    handleLine(line);
                }
            } catch (IOException e) {
                if (Thread.currentThread() != worker) {
                    return;
                }
            } finally {
                closeQuietly(server);
                if (connection == server) {
                    connection = null;
                }
            }

            if (Thread.currentThread() != worker) {
                return;
            }
            if (!lost) {
                lost = true;
                RETRY.drainPermits();
                Platform.runLater(() -> disconnected(me));
            } else {
                Platform.runLater(() -> ATTEMPTS.set(ATTEMPTS.get() + 1));
            }
            try {
                if (RETRY.tryAcquire(RETRY_DELAY, TimeUnit.MILLISECONDS)) {
                    RETRY.drainPermits();
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private static void reconnected(long me, ServerConnection requests) {
        User current = Session.getCurrentUser();
        if (current == null || current.id() != me) {
            closeQuietly(requests);
            return;
        }
        Session.setServerConnection(requests);
        ONLINE.set(true);
        CHANGES.set(CHANGES.get() + 1);
        WISHLIST_CHANGES.set(WISHLIST_CHANGES.get() + 1);
    }
//    private static void reconnected(long me, ServerConnection requests) {
//            User current = Session.getCurrentUser();
//            if (current == null || current.id() != me) {
//                    closeQuietly(requests);
//                    return;
//            }
//
//            Session.setServerConnection(requests);
//            ONLINE.set(true);
//            CHANGES.set(CHANGES.get() + 1);
//            WISHLIST_CHANGES.set(WISHLIST_CHANGES.get() + 1);
//    }

    private static void disconnected(long me) {
        User current = Session.getCurrentUser();
        if (current != null && current.id() == me) {
            ONLINE.set(false);
        }
    }

    private static void handleLine(String line) {
        if ("PING".equals(line) || "PONG".equals(line)) {
            return;
        }
        if (line.startsWith("CHAT_MESSAGE|")) {
            String json = line.substring("CHAT_MESSAGE|".length());
            Platform.runLater(() -> MESSAGE.set(json));
            return;
        }
        if (line.startsWith("GIFT_MESSAGE|")) {
            String json = line.substring("GIFT_MESSAGE|".length());
            Platform.runLater(() -> GIFT_MESSAGE.set(json));
            return;
        }
        IntegerProperty changed = switch (line) {
            case "FRIENDS_CHANGED", "NOTIFICATIONS_CHANGED" ->
                CHANGES;
            case "CATALOG_CHANGED" ->
                CATALOG_CHANGES;
            case "WISHLIST_CHANGED" ->
                WISHLIST_CHANGES;
            default ->
                null;
        };
        if (changed != null) {
            Platform.runLater(() -> changed.set(changed.get() + 1));
        }
    }

    private static void closeQuietly(ServerConnection server) {
        if (server == null) {
            return;
        }
        try {
            server.close();
        } catch (IOException ignored) {
        }
    }
}
