package com.mycompany.common.model;


import com.mycompany.common.model.FriendshipStatus;
import com.mycompany.common.model.User;
import java.time.Instant;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ranamustafa
 */
public record Friendship (User friend, long requesterId , FriendshipStatus Status, Instant createdAt, Instant acceptedAt ) {
    
}
