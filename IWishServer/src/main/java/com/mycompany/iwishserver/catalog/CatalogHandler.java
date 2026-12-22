package com.mycompany.iwishserver.catalog;

import com.mycompany.iwishserver.RequestHandler;

public class CatalogHandler implements RequestHandler {

    private final CatalogService service = new CatalogService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case CatalogActions.CATALOG_LIST:
            case CatalogActions.CATALOG_GET:
            case CatalogActions.CATALOG_ADD:
            case CatalogActions.CATALOG_UPDATE:
            case CatalogActions.CATALOG_DELETE:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        switch (action) {
            case CatalogActions.CATALOG_LIST:
                return service.list();
            case CatalogActions.CATALOG_GET:
                return service.get(0L);
            case CatalogActions.CATALOG_ADD:
                service.add("", "", "", "", "");
                return "OK";
            case CatalogActions.CATALOG_UPDATE:
                service.update(0L, "", "", "", "", "");
                return "OK";
            case CatalogActions.CATALOG_DELETE:
                service.delete(0L);
                return "OK";
            default:
                return "UNKNOWN_ACTION:" + action;
        }
    }
}
