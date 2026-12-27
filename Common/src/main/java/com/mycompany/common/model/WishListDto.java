package com.mycompany.common.model;

import java.time.LocalDateTime;

 public record WishListDto(
        long wishListId,        
        long ownerId,           
        String title,            
        boolean active,          
        LocalDateTime createdAt  
) {}