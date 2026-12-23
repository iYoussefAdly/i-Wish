package com.mycompany.iwishserver.wishlist;

import com.mycompany.iwishserver.RequestHandler;

public class WishListHandler implements RequestHandler {

    private final WishListService service = new WishListService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case WishListActions.WISH_LIST_GET:
            case WishListActions.WISH_ITEMS_GET:
            case WishListActions.WISH_ITEM_ADD:
            case WishListActions.WISH_ITEM_REMOVE:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        switch (action) {
            case WishListActions.WISH_LIST_GET:
                return service.list(userId);
            case WishListActions.WISH_ITEMS_GET:
                return service.items(0L);
            case WishListActions.WISH_ITEM_ADD:
                service.addItem(0L, 0L, "");
                return "OK";
            case WishListActions.WISH_ITEM_REMOVE:
                service.removeItem(0L);
                return "OK";
            default:
                return "UNKNOWN_ACTION:" + action;
        }
    }
}
