/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import java.math.BigDecimal;

/**
 *
 * @author mbp
 */
public record CancelResult(
        boolean ok,
        String errorCode,
        String message,
        int refundedCount,
        BigDecimal refundedAmount
) {

    public static CancelResult success(int refundedCount, BigDecimal refundedAmount) {
        return new CancelResult(true, null, null, refundedCount, refundedAmount);
    }

    public static CancelResult failure(String errorCode, String message) {
        return new CancelResult(false, errorCode, message, 0, BigDecimal.ZERO.setScale(2));
    }
}
