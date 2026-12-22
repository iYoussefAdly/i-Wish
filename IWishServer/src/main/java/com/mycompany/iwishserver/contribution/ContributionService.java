/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

/**
 *
 * @author mbp
 */
public class ContributionService {

    public ContributionResult contribute(long contributorId, long wishItemId, String amountText, String requestKeyText) {

        if (contributorId <= 0) {
            return ContributionResult.failure("UNAUTHENTICATED", "Sign in first.");
        }
        if (wishItemId <= 0) {
            return ContributionResult.failure("VALIDATION", "wishItemId must be positive.");
        }

        if (requestKeyText == null || requestKeyText.trim().isEmpty()) {
            return ContributionResult.failure("VALIDATION", "requestKey must be a UUID.");
        }

        String cleanRequestKey = requestKeyText.trim();
        if (!cleanRequestKey.matches(
                "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")) {
            return ContributionResult.failure("VALIDATION", "requestKey must be a UUID.");
        }
        try {
            UUID.fromString(cleanRequestKey);
        } catch (IllegalArgumentException e) {
            return ContributionResult.failure("VALIDATION", "requestKey must be a UUID.");
        }

        if (amountText == null || amountText.trim().isEmpty()) {
            return ContributionResult.failure("VALIDATION", "amount is required.");
        }

        String cleanAmount = amountText.trim();
        if (!cleanAmount.matches("\\d+(\\.\\d{1,2})?")) {
            return ContributionResult.failure("VALIDATION",
                    "amount must be a positive number with at most 2 decimals.");
        }

        BigDecimal amount;
        try {
            amount = new BigDecimal(cleanAmount);
        } catch (NumberFormatException e) {
            return ContributionResult.failure("VALIDATION",
                    "amount must be a positive number with at most 2 decimals.");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return ContributionResult.failure("VALIDATION", "amount must be a positive number with at most 2 decimals.");
        }
        if (amount.compareTo(new BigDecimal("99999999.99")) > 0) {
            return ContributionResult.failure("VALIDATION",
                    "amount exceeds the maximum allowed (99999999.99).");
        }

        if (amount.scale() > 2) {
            return ContributionResult.failure("VALIDATION", "amount must be a positive number with at most 2 decimals.");
        }

        amount = amount.setScale(2, RoundingMode.UNNECESSARY);

        return ContributionResult.failure("INTERNAL", "Not implemented yet.");
    }

}
