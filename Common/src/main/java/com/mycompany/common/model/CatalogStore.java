package com.mycompany.common.model;

import java.math.BigDecimal;
import java.util.List;

public final class CatalogStore {
    
    public static final List<CatalogItemDto> giftItems = List.of(
            new CatalogItemDto(1, "Wireless headphones", "Over-ear, noise cancelling",
                    "Electronics", new BigDecimal("3200.00"), "gifts/headphones.png"),
            new CatalogItemDto(2, "Mechanical keyboard", "Compact layout, backlit",
                    "Electronics", new BigDecimal("2400.00"), "gifts/keyboard.png"),
            new CatalogItemDto(3, "E-book reader", "6-inch display",
                    "Electronics", new BigDecimal("5500.00"), "gifts/book.png"),
            new CatalogItemDto(4, "Instant camera", "Prints small photos on the spot",
                    "Electronics", new BigDecimal("4800.00"), "gifts/camera.png"),
            new CatalogItemDto(5, "Leather backpack", "Fits a 15-inch laptop",
                    "Fashion", new BigDecimal("1850.00"), "gifts/backpack.png"),
            new CatalogItemDto(6, "Classic wristwatch", "Steel case, leather strap",
                    "Fashion", new BigDecimal("2750.00"), "gifts/watch.png"),
            new CatalogItemDto(7, "Coffee grinder", "Manual, ceramic burr",
                    "Home", new BigDecimal("950.00"), "gifts/coffee.png"),
            new CatalogItemDto(8, "Desk lamp", "Dimmable, warm and cold light",
                    "Home", new BigDecimal("600.00"), "gifts/lamp.png"),
            new CatalogItemDto(9, "Board game", "2 to 6 players",
                    "Games", new BigDecimal("780.00"), "gifts/dice.png"),
            new CatalogItemDto(10, "Watercolour set", "24 colours with brushes",
                    "Art", new BigDecimal("450.00"), "gifts/palette.png")
    );

}
