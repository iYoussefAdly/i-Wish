package com.mycompany.iwishserver.wishlist;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.RequestHandler;
import com.mycompany.iwishserver.contribution.CancelResult;

public class WishListHandler implements RequestHandler {

    private final WishListService service = new WishListService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case WishListActions.WISH_LIST_GET:
            case WishListActions.WISH_LIST_SAVE:
            case WishListActions.WISH_LIST_DELETE:
            case WishListActions.WISH_ITEMS_GET:
            case WishListActions.WISH_ITEM_ADD:
            case WishListActions.WISH_ITEM_REMOVE:
            case WishListActions.WISH_CELEBRATION_GET:
            case WishListActions.FRIEND_WISH_LIST_GET:
            case WishListActions.FRIEND_WISH_ITEMS_GET:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case WishListActions.WISH_LIST_GET:
                    return service.get(userId);
                case WishListActions.WISH_LIST_SAVE:
                    return service.save(userId, payload);
                case WishListActions.WISH_LIST_DELETE:
                    return service.delete(userId);
                case WishListActions.WISH_ITEMS_GET:
                    return service.items(userId);
                case WishListActions.WISH_ITEM_ADD:
                    return service.addItem(userId, parseId(payload));
                case WishListActions.WISH_ITEM_REMOVE:
                    return removeItemJson(userId, payload);
                case WishListActions.WISH_CELEBRATION_GET:
                    return celebrationJson(userId, payload);
                case WishListActions.FRIEND_WISH_LIST_GET:
                    return service.friendList(userId, parseId(payload));
                case WishListActions.FRIEND_WISH_ITEMS_GET:
                    return service.friendItems(userId, parseId(payload));
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (NumberFormatException ex) {
            return "INVALID_INPUT";
        } catch (RuntimeException ex) {
            return "ERROR";
        }
    }

    private String removeItemJson(long userId, String payload) {
        long wishItemId;
        try {
            wishItemId = parseId(payload);
        } catch (NumberFormatException ex) {
            return errorJson("VALIDATION", "wishItemId must be a positive number.");
        }
        CancelResult result = service.removeItem(userId, wishItemId);
        if (result.ok()) {
            JsonObject out = new JsonObject();
            out.addProperty("ok", true);
            out.addProperty("refundedCount", result.refundedCount());
            out.addProperty("refundedAmount", result.refundedAmount().toPlainString());
            return gson.toJson(out);
        }
        return errorJson(result.errorCode(), result.message());
    }

    private String celebrationJson(long userId, String payload) {
        long wishItemId;
        try {
            wishItemId = parseId(payload);
        } catch (NumberFormatException ex) {
            return errorJson("VALIDATION", "wishItemId must be a positive number.");
        }
        try {
            return service.celebration(userId, wishItemId);
        } catch (RuntimeException ex) {
            return errorJson("INTERNAL", "Could not load the celebration.");
        }
    }

    private String errorJson(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode == null ? "INTERNAL" : errorCode);
        out.addProperty("message", message == null ? "" : message);
        return gson.toJson(out);
    }

    private long parseId(String payload) {
        if (payload == null || payload.isBlank()) {
            throw new NumberFormatException("Missing id");
        }
        return Long.parseLong(payload.trim());
    }
}
