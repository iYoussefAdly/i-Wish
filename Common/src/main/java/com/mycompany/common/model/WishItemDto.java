package com.mycompany.common.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

   enum WishItemStatus {
    ACTIVE, COMPLETED, CANCELLED
}

public record WishItemDto(
        long wishItemId,         
        long wishListId,         
        long itemId,            
        BigDecimal targetPrice, 
        WishItemStatus status,   
        LocalDateTime addedAt,
        LocalDateTime completedAt,  
        BigDecimal raised,       
        BigDecimal remaining     
) {

    public WishItemDto(long wishItemId, long wishListId, long itemId,
                       BigDecimal targetPrice, WishItemStatus status,
                       LocalDateTime addedAt, LocalDateTime completedAt) {
        this(wishItemId, wishListId, itemId, targetPrice, status,
             addedAt, completedAt, BigDecimal.ZERO, targetPrice);
    }
}