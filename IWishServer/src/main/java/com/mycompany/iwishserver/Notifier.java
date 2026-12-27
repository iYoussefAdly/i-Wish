/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author ranamustafa
 */
public final class Notifier {

    private static final Map<Long, Set<BufferedWriter>> CLIENTS = new ConcurrentHashMap<>();

    static {

        Executors.newSingleThreadScheduledExecutor(task -> {
            Thread thread = new Thread(task, "iwish-ping");
            thread.setDaemon(true);
            return thread;
        }).scheduleAtFixedRate(() -> broadcast("PING"), 5, 5, TimeUnit.SECONDS);
    }

    public static void subscribe(long userId, BufferedWriter out) {
        CLIENTS.computeIfAbsent(userId, id -> ConcurrentHashMap.newKeySet()).add(out);
    }

    public static void unsubscribe(BufferedWriter out) {
        CLIENTS.values().forEach(set -> set.remove(out));
    }

    public static void push(long userId, String message) {
        for (BufferedWriter out : CLIENTS.getOrDefault(userId, Set.of())) {
            synchronized (out) {
                try {
                    out.write(message);
                    out.newLine();
                    out.flush();
                } catch (IOException e) {
                    unsubscribe(out);
                }
            }
        }
    }

    public static void broadcast(String message) {
        CLIENTS.keySet().forEach(userId -> push(userId, message));
    }

    public static boolean isOnline(long userId) {
        return !CLIENTS.getOrDefault(userId, Set.of()).isEmpty();
    }
}
