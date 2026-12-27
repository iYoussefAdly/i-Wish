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
public record ContributionResult(
        boolean ok,
        String errorCode,
        String message,
        BigDecimal raised,
        BigDecimal remaining,
        boolean completed
) {

    public static ContributionResult success(BigDecimal raised, BigDecimal remaining, boolean completed) {

        return new ContributionResult(true,null,null,raised, remaining, completed);
    }

    public static ContributionResult failure(String errorCode, String message) {
        return new ContributionResult(false, errorCode, message, null, null, false);
    }
}
