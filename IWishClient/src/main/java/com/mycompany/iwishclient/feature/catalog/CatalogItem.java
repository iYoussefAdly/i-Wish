package com.mycompany.iwishclient.feature.catalog;

import java.math.BigDecimal;

// Temporary: move to Common once the client depends on it.
public class CatalogItem {
    public final long id;
    public final String name, description, category, image;
    public final BigDecimal price;

    public CatalogItem(long id, String name, String description, String category, String price, String image) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = new BigDecimal(price);
        this.image = image;
    }
}
