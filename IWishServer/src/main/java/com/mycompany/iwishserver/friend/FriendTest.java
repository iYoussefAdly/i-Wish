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
//      test send friend request
//      System.out.println(service.sendRequest(1, 2)); 
//      System.out.println(service.sendRequest(2, 1));

//      test list friend request 
//      System.out.println("requests of 2: " + service.listRequests(2));
//      System.out.println("requests of 1: " + service.listRequests(1));

//      test respond to friend request
//      System.out.println(service.respondToRequest(2, 1, true));   
//      System.out.println(service.respondToRequest(2, 1, true));   
//      System.out.println("requests of 1: " + service.listRequests(1));

//      test friend lis 
//      System.out.println("friends of 1: " + service.listFriends(1));
//      System.out.println("friends of 2: " + service.listFriends(2));

//      test remove friends
//      System.out.println("friends of 1: " + service.listFriends(1));
//      System.out.println(service.removeFriend(1, 2));
//      System.out.println(service.removeFriend(1, 2));
//      System.out.println("friends of 1: " + service.listFriends(1));
        Database.stop();
    }
}
