package com.mycompany.iwishserver.wishlist;

import com.mycompany.iwishserver.RequestHandler;

public class WishListHandler implements RequestHandler {

    private final WishListService service = new WishListService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case WishListActions.WISH_LIST_GET:
            case WishListActions.WISH_LIST_SAVE:
            case WishListActions.WISH_LIST_DELETE:
            case WishListActions.WISH_ITEMS_GET:
            case WishListActions.WISH_ITEM_ADD:
            case WishListActions.WISH_ITEM_REMOVE:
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
                    return service.removeItem(userId, parseId(payload));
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

    private long parseId(String payload) {
        if (payload == null || payload.isBlank()) {
            throw new NumberFormatException("Missing id");
        }
        return Long.parseLong(payload.trim());
    }
}
