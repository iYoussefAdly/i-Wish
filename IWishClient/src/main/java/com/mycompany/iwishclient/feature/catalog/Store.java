package com.mycompany.iwishclient.feature.catalog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.mycompany.iwishclient.App;

/** In-memory data until ServerConnection exists. Rows match the catalog_item table. */
public final class Store {
    public static String listTitle;
    public static final List<CatalogItem> MINE = new ArrayList<>();
    public static final List<CatalogItem> CATALOG = Arrays.asList(
            item(1, "Wireless headphones", "Over-ear, noise cancelling", "Electronics", "3200.00", "headphones.png"),
            item(2, "Mechanical keyboard", "Compact layout, backlit", "Electronics", "2400.00", "keyboard.png"),
            item(3, "E-book reader", "6-inch display", "Electronics", "5500.00", "book.png"),
            item(4, "Instant camera", "Prints small photos on the spot", "Electronics", "4800.00", "camera.png"),
            item(5, "Leather backpack", "Fits a 15-inch laptop", "Fashion", "1850.00", "backpack.png"),
            item(6, "Classic wristwatch", "Steel case, leather strap", "Fashion", "2750.00", "watch.png"),
            item(7, "Coffee grinder", "Manual, ceramic burr", "Home", "950.00", "coffee.png"),
            item(8, "Desk lamp", "Dimmable, warm and cold light", "Home", "600.00", "lamp.png"),
            item(9, "Board game", "2 to 6 players", "Games", "780.00", "dice.png"),
            item(10, "Watercolour set", "24 colours with brushes", "Art", "450.00", "palette.png"));

    private static CatalogItem item(long id, String n, String d, String c, String p, String image) {
        String url = App.class.getResource("images/gifts/" + image).toExternalForm();
        return new CatalogItem(id, n, d, c, p, url);
    }
}
