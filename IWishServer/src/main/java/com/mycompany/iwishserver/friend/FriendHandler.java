/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author ranamustafa
 */
public class FriendHandler implements RequestHandler {
    
    private final FriendService service = new FriendService();
    
    
     @Override
    public boolean supports(String action) {
        switch (action) {
            case FriendActions.FRIEND_LIST:
            case FriendActions.FRIEND_REQUEST_LIST:
            case FriendActions.FRIEND_REQUEST_SEND:
            case FriendActions.FRIEND_REQUEST_RESPOND:
            case FriendActions.FRIEND_REMOVE:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload ) {
        switch (action) {
           case FriendActions.FRIEND_LIST:
                return service.listFriends(userId);
            case FriendActions.FRIEND_REQUEST_LIST:
                return service.listRequests(0L);
            case FriendActions.FRIEND_REQUEST_SEND:
                service.sendRequest(0L, 0L);
                return "OK";
            case FriendActions.FRIEND_REQUEST_RESPOND:
                service.respondToRequest(0L, userId, true);
                return "OK";
            case FriendActions.FRIEND_REMOVE:
                service.removeFriend(0L, 0L);
                return "OK";
            default:
                return "UNKNOWN_ACTION:" + action;
        }
    }
        
}
