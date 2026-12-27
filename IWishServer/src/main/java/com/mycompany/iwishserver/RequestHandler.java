package com.mycompany.iwishserver;

/**
 *
 * @author ranamustafa
 */
 public interface RequestHandler {
    boolean supports(String action);
    String handle(long userId, String action, String payload);
}
