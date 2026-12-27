package com.mycompany.common.model;

import java.math.BigDecimal;

 public record CatalogItemDto(
        long itemId,           
        String name,           
        String description,    
        String category,       
        BigDecimal price,     
        String image           
) {}