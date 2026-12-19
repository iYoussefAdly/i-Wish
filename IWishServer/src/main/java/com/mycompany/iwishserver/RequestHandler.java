package com.mycompany.iwishserver;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ranamustafa
 */
public interface RequestHandler {
    boolean supports(String action);
    String handle(String action , String payload);
}
