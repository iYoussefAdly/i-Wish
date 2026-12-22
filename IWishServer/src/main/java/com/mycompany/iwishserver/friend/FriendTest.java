/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.iwishserver.db.Database;

/**
 *
 * @author ranamustafa
 */
public class FriendTest {
public static void main(String[] args) {
        Database.start();
        FriendService service = new FriendService();
        System.out.println(service.sendRequest(1, 2));
        System.out.println(service.sendRequest(2, 1));
        Database.stop();
    }
}
