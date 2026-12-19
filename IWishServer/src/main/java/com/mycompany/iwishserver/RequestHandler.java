package com.mycompany.iwishserver;

public interface RequestHandler {
    boolean supports(String action);
    String handle(long userId, String action, String payload);
}
