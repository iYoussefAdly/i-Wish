package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.scene.image.Image;

public class CatalogClientService {

    public record CatalogEntry(CatalogItemDto item, boolean hasPicture) { }

    private final Map<Long, CatalogItemDto> cache = new HashMap<>();
    // static: kept while the app is open, so each picture is downloaded once
    private static final Map<Long, Image> pictures = new HashMap<>();

    private String request(String line) {
        ServerConnection connection = Session.getServerConnection();
        if (connection == null || !connection.isConnected()) {
            return "OFFLINE";
        }
        try {
            synchronized (connection) {
                connection.sendLine(line);
                String response = connection.readLine();
                return response == null ? "OFFLINE" : response.trim();
            }
        } catch (IOException ex) {
            return "OFFLINE";
        }
    }

    private long userId() {
        return Session.getCurrentUser() == null ? 0L : Session.getCurrentUser().id();
    }

    public List<CatalogEntry> list(String search) {
        List<CatalogEntry> result = new ArrayList<>();
        String safe = search == null ? "" : search.replace("|", " ").replace(";", " ").trim();
        String response = request("CATALOG_LIST|" + userId() + "|" + safe);
        if (!response.startsWith("OK|")) {
            return result;
        }
        for (String row : response.substring(3).split(";", -1)) {
            String[] f = row.split("\\|", -1);
            if (f.length < 6) {
                continue;
            }
            String image = f.length > 6 && !f[6].isBlank() ? f[6] : null;
            CatalogItemDto item = new CatalogItemDto(
                    Long.parseLong(f[0]), f[1], f[2], f[3], new BigDecimal(f[4]), image);
            cache.put(item.itemId(), item);
            result.add(new CatalogEntry(item, "1".equals(f[5])));
        }
        return result;
    }

    public Image cachedPicture(long itemId) {
        return pictures.get(itemId);
    }

    public Image picture(long itemId) {
        if (pictures.containsKey(itemId)) {
            return pictures.get(itemId);
        }
        String response = request("CATALOG_PICTURE|" + userId() + "|" + itemId);
        if (!response.startsWith("OK|") || response.length() <= 3) {
            return null;
        }
        try {
            byte[] bytes = Base64.getDecoder().decode(response.substring(3));
            Image image = new Image(new ByteArrayInputStream(bytes));
            pictures.put(itemId, image);
            return image;
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    public CatalogItemDto find(long itemId) {
        if (!cache.containsKey(itemId)) {
            list("");
        }
        return cache.get(itemId);
    }
}