/*
         * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
         * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.Notifier;
import com.mycompany.iwishserver.notification.NotificationService;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mbp
 */
public class ContributionService {

    private static final Logger LOG = LoggerFactory.getLogger(ContributionService.class);
    private final NotificationService notificationService = new NotificationService();

    private record WishItemRow(long wishListId, long ownerId, String itemName, BigDecimal targetPrice, String status) {}

    private record RefundRow(long contributorId, BigDecimal amount) {}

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

        String canonicalRequestKey;
        try {
            canonicalRequestKey = UUID.fromString(cleanRequestKey).toString();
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
        Set<Long> notifyRecipients = new LinkedHashSet<>();

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);
            try {

                Long existingWishItemId = findExistingWishItemId(conn, contributorId, canonicalRequestKey, false);
                if (existingWishItemId != null) {
                    ContributionResult result = loadProgress(conn, existingWishItemId);
                    conn.commit();
                    return result;
                }

                WishItemRow wishItem = lockWishItem(conn, wishItemId);
                if (wishItem == null) {
                    conn.commit();
                    return ContributionResult.failure("NOT_FOUND", "Wish item not found.");
                }

                existingWishItemId = findExistingWishItemId(conn, contributorId, canonicalRequestKey, true);
                if (existingWishItemId != null) {
                    ContributionResult result = loadProgress(conn, existingWishItemId);
                    conn.commit();
                    return result;
                }

                if (!"ACTIVE".equals(wishItem.status())) {
                    conn.commit();
                    String msg = "COMPLETED".equals(wishItem.status())
                            ? "This wish has already been completed."
                            : "This wish has been cancelled.";
                    return ContributionResult.failure("CONFLICT", msg);
                }

                if (wishItem.ownerId() == contributorId) {
                    conn.commit();
                    return ContributionResult.failure("CONFLICT", "You cannot contribute to your own wish.");
                }

                BigDecimal raised = calculateRaisedForUpdate(conn, wishItemId);

                BigDecimal remaining = wishItem.targetPrice().subtract(raised);
                if (amount.compareTo(remaining) > 0) {
                    conn.commit();
                    return ContributionResult.failure(
                            "AMOUNT_EXCEEDS_REMAINING",
                            "Amount exceeds the remaining " + remaining.toPlainString() + "."
                    );
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO contribution (wish_item_id, contributor_id, amount, status, request_key) "
                        + "VALUES (?, ?, ?, 'ACTIVE', ?)")) {
                    ps.setLong(1, wishItemId);
                    ps.setLong(2, contributorId);
                    ps.setBigDecimal(3, amount);
                    ps.setString(4, canonicalRequestKey);
                    ps.executeUpdate();
                }

                BigDecimal newRaised = raised.add(amount);
                BigDecimal newRemaining = wishItem.targetPrice().subtract(newRaised);
                boolean completed = newRaised.compareTo(wishItem.targetPrice()) == 0;

                // Locking (current) read so contributions committed by other
                // transactions are visible even under REPEATABLE READ.
                Set<Long> contributorIds = new LinkedHashSet<>();
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT contributor_id FROM contribution "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE' "
                        + "ORDER BY contribution_id FOR UPDATE")) {
                    ps.setLong(1, wishItemId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            contributorIds.add(rs.getLong("contributor_id"));
                        }
                    }
                }

                // Tell the other people who already contributed to this gift
                // that this contributor also chipped in.
                if (!completed) {
                    String actorName = null;
                    for (Long recipientId : contributorIds) {
                        if (recipientId.longValue() == contributorId) {
                            continue;
                        }
                        if (actorName == null) {
                            actorName = findDisplayName(conn, contributorId);
                        }
                        String contributedBody = actorName + " also chipped in " + amount.toPlainString()
                                + " EGP for \"" + wishItem.itemName() + "\", a gift you contributed to.";

                        notificationService.create(
                                conn,
                                recipientId,
                                NotificationType.GIFT_CONTRIBUTION,
                                contributorId,
                                wishItemId,
                                contributedBody
                        );
                        notifyRecipients.add(recipientId);
                    }
                }

                if (completed) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE wish_item "
                            + "SET status = 'COMPLETED', completed_at = NOW(3) "
                            + "WHERE wish_item_id = ? AND status = 'ACTIVE'")) {
                        ps.setLong(1, wishItemId);
                        int updated = ps.executeUpdate();

                        if (updated != 1) {
                            conn.rollback();
                            LOG.error("Expected 1 wish_item row updated to COMPLETED for wishItemId={}, got {}",
                                    wishItemId, updated);
                            return ContributionResult.failure("INTERNAL", "Could not save the contribution.");
                        }
                    }

                    String fundedBody = "The gift \"" + wishItem.itemName() + "\" you contributed to is now fully funded!";
                    for (Long recipientId : contributorIds) {
                        notificationService.create(
                                conn,
                                recipientId,
                                NotificationType.GIFT_FUNDED,
                                contributorId,
                                wishItemId,
                                fundedBody
                        );
                        notifyRecipients.add(recipientId);
                    }

                    String receivedBody = "Your wish \"" + wishItem.itemName()
                            + "\" has been fully funded! A surprise from your friends is waiting for you.";
                    notificationService.create(
                            conn,
                            wishItem.ownerId(),
                            NotificationType.GIFT_RECEIVED,
                            contributorId,
                            wishItemId,
                            receivedBody
                    );
                    notifyRecipients.add(wishItem.ownerId());
                }
                conn.commit();
                for (Long recipientId : notifyRecipients) {
                    Notifier.push(recipientId, "NOTIFICATIONS_CHANGED");
                }
                return ContributionResult.success(
                        newRaised.setScale(2),
                        newRemaining.setScale(2),
                        completed
                );

            } catch (SQLIntegrityConstraintViolationException e) {
                conn.rollback();

                if (e.getErrorCode() == 1062) {
                    Long existingWishItemId = findExistingWishItemId(conn, contributorId, canonicalRequestKey, false);
                    if (existingWishItemId != null) {
                        ContributionResult result = loadProgress(conn, existingWishItemId);
                        conn.commit();
                        return result;
                    }
                    conn.commit();
                }
                LOG.error("Could not save contribution", e);
                return ContributionResult.failure("INTERNAL", "Could not save the contribution.");

            } catch (SQLException e) {
                conn.rollback();
                LOG.error("Could not save contribution", e);
                return ContributionResult.failure("INTERNAL", "Could not save the contribution.");
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException e) {
            LOG.error("Could not save contribution", e);
            return ContributionResult.failure("INTERNAL", "Could not save the contribution.");
        }
    }

    public CancelResult cancelWishItem(long requesterId, long wishItemId) {
        if (requesterId <= 0) {
            return CancelResult.failure("UNAUTHENTICATED", "Sign in first.");
        }
        if (wishItemId <= 0) {
            return CancelResult.failure("VALIDATION", "wishItemId must be positive.");
        }

        Set<Long> notifyRecipients = new LinkedHashSet<>();
        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);
            try {
                WishItemRow wishItem = lockWishItem(conn, wishItemId);
                if (wishItem == null) {
                    conn.commit();
                    return CancelResult.failure("NOT_FOUND", "Wish item not found.");
                }

                if (wishItem.ownerId() != requesterId) {
                    conn.commit();
                    return CancelResult.failure("CONFLICT", "You can only cancel your own wish items.");
                }

                if ("COMPLETED".equals(wishItem.status())) {
                    conn.commit();
                    return CancelResult.failure("CONFLICT", "Completed wishes cannot be cancelled.");
                }
                if ("CANCELLED".equals(wishItem.status())) {
                    conn.commit();
                    return CancelResult.failure("CONFLICT", "This wish has already been cancelled.");
                }

                List<RefundRow> activeContributions = new ArrayList<>();
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT contributor_id, amount FROM contribution "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE' FOR UPDATE")) {
                    ps.setLong(1, wishItemId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            activeContributions.add(new RefundRow(
                                    rs.getLong("contributor_id"),
                                    rs.getBigDecimal("amount")
                            ));
                        }
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE wish_item SET status = 'CANCELLED' "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE'")) {
                    ps.setLong(1, wishItemId);
                    if (ps.executeUpdate() != 1) {
                        conn.rollback();
                        return CancelResult.failure("CONFLICT", "Could not cancel the wish item.");
                    }
                }

                int refundedCount = 0;
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE contribution SET status = 'REFUNDED' "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE'")) {
                    ps.setLong(1, wishItemId);
                    refundedCount = ps.executeUpdate();
                }

                BigDecimal refundedTotal = BigDecimal.ZERO;
                for (RefundRow c : activeContributions) {
                    refundedTotal = refundedTotal.add(c.amount());
                    String body = "Your contribution of " + c.amount().setScale(2).toPlainString()
                            + " for \"" + wishItem.itemName() + "\" has been refunded.";
                    notificationService.create(
                            conn,
                            c.contributorId(),
                            NotificationType.CONTRIBUTION_REFUNDED,
                            requesterId,
                            wishItemId,
                            body
                    );
                    notifyRecipients.add(c.contributorId());
                }

                conn.commit();
                for (Long recipientId : notifyRecipients) {
                    Notifier.push(recipientId, "NOTIFICATIONS_CHANGED");
                }
                return CancelResult.success(refundedCount, refundedTotal.setScale(2));

            } catch (SQLException e) {
                conn.rollback();
                LOG.error("Could not cancel wish item", e);
                return CancelResult.failure("INTERNAL", "Could not cancel the wish item.");
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException e) {
            LOG.error("Could not cancel wish item", e);
            return CancelResult.failure("INTERNAL", "Could not cancel the wish item.");
        }
    }

    private Long findExistingWishItemId(Connection conn, long contributorId, String requestKey, boolean forUpdate)
            throws SQLException {
        String sql = "SELECT wish_item_id FROM contribution WHERE contributor_id = ? AND request_key = ?"
                + (forUpdate ? " FOR UPDATE" : "");
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, contributorId);
            ps.setString(2, requestKey);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong("wish_item_id") : null;
            }
        }
    }

    private ContributionResult loadProgress(Connection conn, long wishItemId) throws SQLException {
        String itemSql = "SELECT target_price, status FROM wish_item WHERE wish_item_id = ? FOR UPDATE";
        BigDecimal targetPrice;
        String status;
        try (PreparedStatement ps = conn.prepareStatement(itemSql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return ContributionResult.failure("NOT_FOUND", "Wish item not found.");
                }
                targetPrice = rs.getBigDecimal("target_price");
                status = rs.getString("status");
            }
        }

        BigDecimal raised = calculateRaisedForUpdate(conn, wishItemId);
        BigDecimal remaining = targetPrice.subtract(raised);
        boolean completed = "COMPLETED".equals(status);
        return ContributionResult.success(raised.setScale(2), remaining.setScale(2), completed);
    }

    private String findDisplayName(Connection conn, long userId) throws SQLException {
        String sql = "SELECT display_name FROM user_app WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("display_name") : "A friend";
            }
        }
    }

    private WishItemRow lockWishItem(Connection conn, long wishItemId) throws SQLException {
        String sql = "SELECT wi.wish_list_id, wl.owner_id, ci.name AS item_name, wi.target_price, wi.status "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "WHERE wi.wish_item_id = ? "
                + "FOR UPDATE OF wi";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new WishItemRow(
                        rs.getLong("wish_list_id"),
                        rs.getLong("owner_id"),
                        rs.getString("item_name"),
                        rs.getBigDecimal("target_price"),
                        rs.getString("status")
                );
            }
        }
    }

    private BigDecimal calculateRaisedForUpdate(Connection conn, long wishItemId) throws SQLException {
        String sql = "SELECT amount FROM contribution WHERE wish_item_id = ? AND status = 'ACTIVE' FOR UPDATE";
        BigDecimal raised = BigDecimal.ZERO;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    raised = raised.add(rs.getBigDecimal("amount"));
                }
            }
        }
        return raised;
    }
}
