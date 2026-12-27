/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.contribution;

/**
 *
 * @author mbp
 */
import java.math.BigDecimal;

public record ContributionResponse(
        boolean ok,
        String errorCode,
        String message,
        BigDecimal raised,
        BigDecimal remaining,
        boolean completed
        ) {

    public static ContributionResponse success(BigDecimal raised, BigDecimal remaining, boolean completed) {
        return new ContributionResponse(true, null, null, raised, remaining, completed);
    }

    public static ContributionResponse failure(String errorCode, String message) {
        return new ContributionResponse(false, errorCode, message, null, null, false);
    }
}
