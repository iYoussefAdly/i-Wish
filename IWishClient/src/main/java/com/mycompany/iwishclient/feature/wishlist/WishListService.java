package com.mycompany.iwishclient.feature.wishlist;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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

    public record WishList(long wishListId, String title) {

    }

    public record WishItem(long wishItemId, long itemId, String name, String category,
            BigDecimal targetPrice, BigDecimal raised, BigDecimal remaining, BigDecimal mine,
            List<String> givers) {

    }

    public record FriendWishList(long friendUserId, String displayName, String title) {

    }

    public record RemoveResult(boolean ok, String errorCode, String message,
            int refundedCount, BigDecimal refundedAmount) {

        public static RemoveResult success(int refundedCount, BigDecimal refundedAmount) {
            return new RemoveResult(true, null, null, refundedCount,
                    refundedAmount == null ? BigDecimal.ZERO : refundedAmount);
        }

        public static RemoveResult failure(String errorCode, String message) {
            return new RemoveResult(false, errorCode, message, 0, BigDecimal.ZERO);
        }
    }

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

    public RemoveResult removeItem(long wishItemId) {
        String response = request("WISH_ITEM_REMOVE|" + userId() + "|" + wishItemId);
        if ("OFFLINE".equals(response)) {
            return RemoveResult.failure("INTERNAL", "Cannot reach the server. Please try again.");
        }
        try {
            JsonElement parsed = JsonParser.parseString(response);
            if (!parsed.isJsonObject()) {
                return RemoveResult.failure("INTERNAL", "Invalid server response.");
            }
            JsonObject data = parsed.getAsJsonObject();
            boolean ok = data.has("ok") && !data.get("ok").isJsonNull() && data.get("ok").getAsBoolean();
            if (!ok) {
                String code = data.has("errorCode") && !data.get("errorCode").isJsonNull()
                        ? data.get("errorCode").getAsString() : "INTERNAL";
                String message = data.has("message") && !data.get("message").isJsonNull()
                        ? data.get("message").getAsString() : "";
                return RemoveResult.failure(code, message);
            }
            int count = data.has("refundedCount") && !data.get("refundedCount").isJsonNull()
                    ? data.get("refundedCount").getAsInt() : 0;
            BigDecimal amount = data.has("refundedAmount") && !data.get("refundedAmount").isJsonNull()
                    ? new BigDecimal(data.get("refundedAmount").getAsString()) : BigDecimal.ZERO;
            return RemoveResult.success(count, amount);
        } catch (RuntimeException ex) {
            return RemoveResult.failure("INTERNAL", "Invalid server response.");
        }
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
            BigDecimal mine = f.length > 7 ? new BigDecimal(f[7]) : BigDecimal.ZERO;
            List<String> givers = f.length > 8 && !f[8].isBlank()
                    ? List.of(f[8].split("\t")) : List.of();
            items.add(new WishItem(Long.parseLong(f[0]), Long.parseLong(f[1]), f[2],
                    f[3], new BigDecimal(f[4]), raised, remaining, mine, givers));

        }
        return items;
    }

}
