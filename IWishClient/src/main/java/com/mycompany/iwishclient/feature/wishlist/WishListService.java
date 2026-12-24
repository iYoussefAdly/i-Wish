 
 

package com.mycompany.iwishclient.feature.wishlist;

import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MARINA
 */

public class WishListService {

    public record WishList(long wishListId, String title) { }

    public record WishItem(long wishItemId, long itemId, String name, String category,
                           BigDecimal targetPrice, BigDecimal raised, BigDecimal remaining) { }

    public record FriendWishList(long friendUserId, String displayName, String title) { }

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

    // ===== My wish list =====

    public WishList getList() {
        String response = request("WISH_LIST_GET|" + userId());
        if (!response.startsWith("OK|")) {
            return null;
        }
        String[] parts = response.split("\\|", -1);
        return parts.length >= 3 ? new WishList(Long.parseLong(parts[1]), parts[2]) : null;
    }

    public String saveList(String title) {
        if (title == null || title.isBlank()) {
            return "INVALID_INPUT";
        }
        String safe = title.replace("|", " ").replace(";", " ").trim();
        return request("WISH_LIST_SAVE|" + userId() + "|" + safe);
    }

    public String deleteList() {
        return request("WISH_LIST_DELETE|" + userId());
    }

    public List<WishItem> getItems() {
        return parseItems(request("WISH_ITEMS_GET|" + userId()));
    }

    public String addItem(long itemId) {
        return request("WISH_ITEM_ADD|" + userId() + "|" + itemId);
    }

    public String removeItem(long wishItemId) {
        return request("WISH_ITEM_REMOVE|" + userId() + "|" + wishItemId);
    }

    // ===== Friend's wish list =====

    public FriendWishList getFriendList(long friendUserId) {
        String response = request("FRIEND_WISH_LIST_GET|" + userId() + "|" + friendUserId);
        if (!response.startsWith("OK|")) {
            return null;
        }
        String[] parts = response.split("\\|", -1);
        return parts.length >= 4
                ? new FriendWishList(Long.parseLong(parts[1]), parts[2], parts[3])
                : null;
    }

    public List<WishItem> getFriendItems(long friendUserId) {
        return parseItems(request("FRIEND_WISH_ITEMS_GET|" + userId() + "|" + friendUserId));
    }

    // ===== Parsing =====

    private List<WishItem> parseItems(String response) {
        List<WishItem> items = new ArrayList<>();
        if (!response.startsWith("OK|")) {
            return items;
        }
        for (String row : response.substring(3).split(";", -1)) {
            String[] f = row.split("\\|", -1);
            if (f.length < 5) {
                continue;
            }
            BigDecimal raised = f.length > 5 ? new BigDecimal(f[5]) : BigDecimal.ZERO;
            BigDecimal remaining = f.length > 6 ? new BigDecimal(f[6]) : BigDecimal.ZERO;
            items.add(new WishItem(Long.parseLong(f[0]), Long.parseLong(f[1]), f[2],
                    f[3], new BigDecimal(f[4]), raised, remaining));
        }
        return items;
    }
}