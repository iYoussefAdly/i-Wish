/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author ranamustafa
 */
public class FriendService {
    
    public String listFriends(long userId) {
    
        return "";
    }
    
    public String listRequests(long userId) {
        
        return "";
    }
    
    public String sendRequest(long fromId, long toId) {
        
        if(fromId == toId){
        return "INVALID_INPUT";
        }
        String sql = "INSERT INTO friendship (user_low_id, user_high_id, requester_id) VALUES (?, ?, ?)";
        try (Connection connection = Database.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setLong(1, Math.min(fromId, toId));
            preparedStatement.setLong(2, Math.max(fromId, toId));
            preparedStatement.setLong(3, toId);
            preparedStatement.executeUpdate();
            return "OK";
        } catch  (SQLException ex)  {
            if (ex.getErrorCode() == 1026)
                return "ALREADY_EXISTS";
            if(ex.getErrorCode() == 1452)
                return "USER_NOT_FOUND";
                   System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return"DB_ERROR";
        }
    
    }
    
    public void respondToRequest(long requesterId, long userId, boolean accept) {
        if(accept) {
        
        }else{
        
        }
    }
    
    public void removeFriend(long userId, long friendId) {
    
    }
    
}
