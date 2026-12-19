package com.mycompany.common.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * One amount of money a user contributes towards a friend's wish item
 * (maps to the {@code contribution} table).
 *
 * @param contributionId primary key ({@code contribution_id})
 * @param wishItemId     the wish item being funded ({@code wish_item_id})
 * @param contributorId  the user paying ({@code contributor_id})
 * @param amount         money paid in EGP; always positive ({@code amount DECIMAL(10,2)})
 * @param status         active or refunded ({@code status ENUM})
 * @param requestKey     client-generated UUID ({@code request_key CHAR(36)}); together with
 *                       {@code contributorId} it is unique, so resending the same request
 *                       cannot charge the contributor twice
 * @param createdAt      when the contribution was recorded ({@code created_at DATETIME(3)})
 */
public record Contribution(
        long contributionId,
        long wishItemId,
        long contributorId,
        BigDecimal amount,
        ContributionStatus status,
        UUID requestKey,
        LocalDateTime createdAt
) {

    /** True when this contribution no longer counts towards the wish item's raised amount. */
    public boolean isRefunded() {
        return status == ContributionStatus.REFUNDED;
    }

    /** Returns a copy with the given status (used when refunding a contribution). */
    public Contribution withStatus(ContributionStatus newStatus) {
        return new Contribution(contributionId, wishItemId, contributorId, amount,
                newStatus, requestKey, createdAt);
    }
}
