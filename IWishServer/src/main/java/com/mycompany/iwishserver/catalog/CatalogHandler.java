package com.mycompany.iwishserver.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishserver.RequestHandler;
import java.util.Base64;
import java.util.List;

public class CatalogHandler implements RequestHandler {

    private final CatalogService service = new CatalogService();

    @Override
    public boolean supports(String action) {
        return CatalogActions.CATALOG_LIST.equals(action)
                || CatalogActions.CATALOG_PICTURE.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (userId <= 0) {
            return "INVALID_INPUT";
        }
        try {
            if (CatalogActions.CATALOG_LIST.equals(action)) {
                return list(payload);
            }
            if (CatalogActions.CATALOG_PICTURE.equals(action)) {
                return picture(Long.parseLong(payload.trim()));
            }
            return "UNKNOWN_ACTION:" + action;
        } catch (NumberFormatException ex) {
            return "INVALID_INPUT";
        } catch (RuntimeException ex) {
            return "ERROR";
        }
    }

    private String list(String search) {
        List<CatalogItemDto> items = service.findVisible(search);
        if (items.isEmpty()) {
            return "EMPTY";
        }
        StringBuilder result = new StringBuilder();
        for (CatalogItemDto item : items) {
            if (result.length() > 0) {
                result.append(';');
            }
            byte[] picture = CatalogPictureService.get(item.itemId());
            result.append(item.itemId()).append('|')
                    .append(escape(item.name())).append('|')
                    .append(escape(item.description())).append('|')
                    .append(escape(item.category())).append('|')
                    .append(item.price().toPlainString()).append('|')
                    .append(picture != null && picture.length > 0 ? 1 : 0).append('|')
                    .append(escape(item.image()));
        }
        return "OK|" + result;
    }

    private String picture(long itemId) {
        byte[] data = CatalogPictureService.get(itemId);
        return data == null || data.length == 0
                ? "NONE"
                : "OK|" + Base64.getEncoder().encodeToString(data);
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", " ").replace(";", " ")
                .replace("\r", " ").replace("\n", " ").trim();
    }
}