package com.mycompany.common.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;



public record Contribution(
        long contributionId,
        long wishItemId,
        long contributorId,
        BigDecimal amount,
        ContributionStatus status,
        UUID requestKey,
        LocalDateTime createdAt
) {


    public boolean isRefunded() {
        return status == ContributionStatus.REFUNDED;
    }


    public Contribution withStatus(ContributionStatus newStatus) {
        return new Contribution(contributionId, wishItemId, contributorId, amount,
                newStatus, requestKey, createdAt);
    }
}
