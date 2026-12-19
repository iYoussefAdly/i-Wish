package com.mycompany.common.model;

/**
 * Lifecycle of a contribution (maps to the MySQL {@code contribution.status} ENUM).
 *
 * <ul>
 *   <li>{@link #ACTIVE} - the money counts towards the wish item's raised amount.</li>
 *   <li>{@link #REFUNDED} - the money was returned, so it is excluded from the raised amount.</li>
 * </ul>
 */
public enum ContributionStatus {
    ACTIVE,
    REFUNDED
}
