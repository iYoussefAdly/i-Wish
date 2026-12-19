/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.common.model;

import java.time.Instant;
import java.util.List;

/**
 *
 * @author ranamustafa
 */
public record Notification (long id, NotificationType type, String body, Long wishItemId, String itemName,
                            List<User> friends, boolean read, Instant createdAt) {
    
    public Notification asRead() {
        return new Notification(id, type, body, wishItemId, itemName, friends, true, createdAt);
    }
}
