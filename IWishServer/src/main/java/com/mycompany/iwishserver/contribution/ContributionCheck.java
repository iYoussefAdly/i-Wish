/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 *
 * @author mbp
 */
public class ContributionCheck {

    private static final String OWNER_EMAIL = "check-owner@iwish.test";
    private static final String USER_A_EMAIL = "check-a@iwish.test";
    private static final String USER_B_EMAIL = "check-b@iwish.test";
    private static final String USER_C_EMAIL = "check-c@iwish.test";
    private static final String CATALOG_ITEM_NAME = "Check item";

    private static int failures = 0;

    public static void main(String[] args) throws Exception {
        ContributionService service = new ContributionService();

        Database.start();
        try {
            cleanup();

            long ownerId = insertUser(OWNER_EMAIL, "check_owner");
            long userAId = insertUser(USER_A_EMAIL, "check_a");
            long userBId = insertUser(USER_B_EMAIL, "check_b");
            long userCId = insertUser(USER_C_EMAIL, "check_c");

            long catalogItemId = insertCatalogItem(CATALOG_ITEM_NAME, new BigDecimal("1000.00"));
            long wishListId = insertWishList(ownerId, "Check List");

            long wi1 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi2 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi3 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi4 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi5 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi6 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi7 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));

            String validKey = UUID.randomUUID().toString();
            checkError("contributorId=0", service.contribute(0, wi1, "10.00", validKey), "UNAUTHENTICATED");
            checkError("wishItemId=0", service.contribute(userAId, 0, "10.00", validKey), "VALIDATION");
            checkError("key empty", service.contribute(userAId, wi1, "10.00", ""), "VALIDATION");
            checkError("key null", service.contribute(userAId, wi1, "10.00", null), "VALIDATION");
            checkError("key invalid", service.contribute(userAId, wi1, "10.00", "1-1-1-1-1"), "VALIDATION");
            checkError("amount empty", service.contribute(userAId, wi1, "", validKey), "VALIDATION");
            checkError("amount 0", service.contribute(userAId, wi1, "0", validKey), "VALIDATION");
            checkError("amount -5", service.contribute(userAId, wi1, "-5", validKey), "VALIDATION");
            checkError("amount 1.234", service.contribute(userAId, wi1, "1.234", validKey), "VALIDATION");
            checkError("amount 1E+2", service.contribute(userAId, wi1, "1E+2", validKey), "VALIDATION");
            checkError("amount abc", service.contribute(userAId, wi1, "abc", validKey), "VALIDATION");

            checkError("wishItemId=999999999",
                    service.contribute(userAId, 999999999L, "10.00", UUID.randomUUID().toString()), "NOT_FOUND");

            checkError("owner contributes to WI1",
                    service.contribute(ownerId, wi1, "100.00", UUID.randomUUID().toString()), "CONFLICT");

            String k1 = UUID.randomUUID().toString();
            ContributionResult r4 = service.contribute(userAId, wi1, "200.00", k1);
            check("4. A 200 on WI1 ok & amounts",
                    r4.ok()
                    && eq(r4.raised(), "200.00")
                    && eq(r4.remaining(), "800.00")
                    && !r4.completed());
            check("4. DB has 1 ACTIVE row on WI1", countContributions(wi1, "ACTIVE") == 1);

            ContributionResult r5 = service.contribute(userAId, wi1, "200.00", k1);
            check("5. Replay K1 ok & same amounts",
                    r5.ok()
                    && eq(r5.raised(), "200.00")
                    && eq(r5.remaining(), "800.00")
                    && !r5.completed());
            check("5. DB still has 1 row on WI1", countContributions(wi1, "ACTIVE") == 1);

            String k2 = UUID.randomUUID().toString();
            checkError("6. B 900 exceeds remaining",
                    service.contribute(userBId, wi1, "900.00", k2), "AMOUNT_EXCEEDS_REMAINING");
            check("6. DB still has 1 row on WI1", countContributions(wi1, "ACTIVE") == 1);

            String k3 = UUID.randomUUID().toString();
            ContributionResult r7 = service.contribute(userBId, wi1, "800.00", k3);
            check("7. B 800 completes WI1",
                    r7.ok()
                    && eq(r7.raised(), "1000.00")
                    && eq(r7.remaining(), "0.00")
                    && r7.completed());
            check("7. DB WI1 status=COMPLETED & completed_at not null", isWishCompleted(wi1));
            check("7. DB WI1 GIFT_RECEIVED for owner = 1",
                    countNotifications(wi1, "GIFT_RECEIVED", ownerId) == 1);
            check("7. DB WI1 GIFT_FUNDED total = 2 (A and B)",
                    countNotifications(wi1, "GIFT_FUNDED", userAId) == 1
                    && countNotifications(wi1, "GIFT_FUNDED", userBId) == 1
                    && countNotifications(wi1, "GIFT_FUNDED", null) == 2);
            check("7. DB WI1 GIFT_CONTRIBUTION = 1 for A only (A paid before B)",
                    countNotifications(wi1, "GIFT_CONTRIBUTION", userAId) == 1
                    && countNotifications(wi1, "GIFT_CONTRIBUTION", userBId) == 0
                    && countNotifications(wi1, "GIFT_CONTRIBUTION", ownerId) == 0
                    && countNotifications(wi1, "GIFT_CONTRIBUTION", null) == 1);
            check("7. DB WI1 total notifications = 4",
                    countNotifications(wi1, null, null) == 4);

            checkError("8a. A 10 new key after completion",
                    service.contribute(userAId, wi1, "10.00", UUID.randomUUID().toString()), "CONFLICT");
            ContributionResult r8b = service.contribute(userBId, wi1, "800.00", k3);
            check("8b. Replay B K3 after completion ok & completed=true",
                    r8b.ok()
                    && eq(r8b.raised(), "1000.00")
                    && eq(r8b.remaining(), "0.00")
                    && r8b.completed());
            check("8b. DB WI1 notifications unchanged (no duplicates)",
                    countNotifications(wi1, "GIFT_RECEIVED", ownerId) == 1
                    && countNotifications(wi1, "GIFT_FUNDED", null) == 2
                    && countNotifications(wi1, "GIFT_CONTRIBUTION", null) == 1
                    && countNotifications(wi1, null, null) == 4);
            ContributionResult[] r9 = runConcurrent(
                    () -> service.contribute(userAId, wi2, "800.00", UUID.randomUUID().toString()),
                    () -> service.contribute(userBId, wi2, "800.00", UUID.randomUUID().toString())
            );
            int ok9 = (r9[0].ok() ? 1 : 0) + (r9[1].ok() ? 1 : 0);
            int exceeds9 = ("AMOUNT_EXCEEDS_REMAINING".equals(r9[0].errorCode()) ? 1 : 0)
                    + ("AMOUNT_EXCEEDS_REMAINING".equals(r9[1].errorCode()) ? 1 : 0);
            check("9. Concurrency WI2: 1 ok & 1 AMOUNT_EXCEEDS_REMAINING", ok9 == 1 && exceeds9 == 1);
            check("9. DB WI2 raised=800, 1 row, status=ACTIVE",
                    eq(sumActive(wi2), "800.00")
                    && countContributions(wi2, "ACTIVE") == 1
                    && "ACTIVE".equals(getWishStatus(wi2)));

            String k4 = UUID.randomUUID().toString();
            ContributionResult[] r10 = runConcurrent(
                    () -> service.contribute(userAId, wi3, "800.00", k4),
                    () -> service.contribute(userAId, wi3, "800.00", k4)
            );
            check("10. Concurrency WI3 same key: both ok, raised=800, remaining=200, completed=false",
                    r10[0].ok() && r10[1].ok()
                    && eq(r10[0].raised(), "800.00") && eq(r10[1].raised(), "800.00")
                    && eq(r10[0].remaining(), "200.00") && eq(r10[1].remaining(), "200.00")
                    && !r10[0].completed() && !r10[1].completed());
            check("10. DB WI3 has 1 row for K4", countContributions(wi3, "ACTIVE") == 1);

            ContributionResult[] r11 = runConcurrent(
                    () -> service.contribute(userAId, wi4, "500.00", UUID.randomUUID().toString()),
                    () -> service.contribute(userBId, wi4, "500.00", UUID.randomUUID().toString())
            );
            int completedTrue11 = (r11[0].completed() ? 1 : 0) + (r11[1].completed() ? 1 : 0);
            int completedFalse11 = (!r11[0].completed() ? 1 : 0) + (!r11[1].completed() ? 1 : 0);
            check("11. Concurrency WI4: both ok, one completed=false & one completed=true",
                    r11[0].ok() && r11[1].ok() && completedTrue11 == 1 && completedFalse11 == 1);
            check("11. DB WI4 status=COMPLETED & total=1000.00",
                    isWishCompleted(wi4) && eq(sumActive(wi4), "1000.00"));
            int received11 = countNotifications(wi4, "GIFT_RECEIVED", ownerId);
            int funded11 = countNotifications(wi4, "GIFT_FUNDED", null);
            check("11. DB WI4 GIFT_RECEIVED = 1 & GIFT_FUNDED = 2",
                    received11 == 1 && funded11 == 2);
            check("11. DB WI4 GIFT_CONTRIBUTION = 1 (to the contributor who paid first)",
                    countNotifications(wi4, "GIFT_CONTRIBUTION", null) == 1);
            checkError("12. cancel requesterId=0", service.cancelWishItem(0, wi5), "UNAUTHENTICATED");
            checkError("12. cancel wishItemId=0", service.cancelWishItem(ownerId, 0), "VALIDATION");
            checkError("12. cancel non-existent", service.cancelWishItem(ownerId, 999999999L), "NOT_FOUND");

            checkError("13. non-owner cannot cancel WI5", service.cancelWishItem(userAId, wi5), "CONFLICT");

            service.contribute(userAId, wi5, "200.00", UUID.randomUUID().toString());
            service.contribute(userBId, wi5, "300.00", UUID.randomUUID().toString());
            CancelResult r14 = service.cancelWishItem(ownerId, wi5);
            check("14. owner cancel WI5 ok & refunded 2 / 500.00",
                    r14.ok()
                    && r14.refundedCount() == 2
                    && eq(r14.refundedAmount(), "500.00"));
            check("14. DB WI5 status=CANCELLED, 0 ACTIVE, 2 REFUNDED, 2 CONTRIBUTION_REFUNDED",
                    "CANCELLED".equals(getWishStatus(wi5))
                    && countContributions(wi5, "ACTIVE") == 0
                    && countContributions(wi5, "REFUNDED") == 2
                    && countNotifications(wi5, "CONTRIBUTION_REFUNDED", userAId) == 1
                    && countNotifications(wi5, "CONTRIBUTION_REFUNDED", userBId) == 1);
            check("14. DB WI5 GIFT_CONTRIBUTION = 1 for A (from B)",
                    countNotifications(wi5, "GIFT_CONTRIBUTION", userAId) == 1
                    && countNotifications(wi5, "GIFT_CONTRIBUTION", userBId) == 0);

            checkError("15. cancel WI5 again (already cancelled)", service.cancelWishItem(ownerId, wi5), "CONFLICT");

            checkError("16. contribute to cancelled WI5",
                    service.contribute(userAId, wi5, "10.00", UUID.randomUUID().toString()), "CONFLICT");

            checkError("17. cancel completed WI1", service.cancelWishItem(ownerId, wi1), "CONFLICT");
            check("17. DB WI1 still COMPLETED", "COMPLETED".equals(getWishStatus(wi1)));

            Object[] r18 = runBoth(
                    () -> service.cancelWishItem(ownerId, wi7),
                    () -> service.contribute(userAId, wi7, "250.00", UUID.randomUUID().toString())
            );
            CancelResult c18 = (CancelResult) r18[0];
            ContributionResult add18 = (ContributionResult) r18[1];
            boolean dbConsistent18 = "CANCELLED".equals(getWishStatus(wi7))
                    && countContributions(wi7, "ACTIVE") == 0
                    && ((add18.ok()
                    && countContributions(wi7, "REFUNDED") == 1
                    && c18.refundedCount() == 1
                    && eq(c18.refundedAmount(), "250.00")
                    && countNotifications(wi7, "CONTRIBUTION_REFUNDED", userAId) == 1)
                    || (!add18.ok()
                    && "CONFLICT".equals(add18.errorCode())
                    && countContributions(wi7, "REFUNDED") == 0
                    && c18.refundedCount() == 0
                    && eq(c18.refundedAmount(), "0.00")
                    && countNotifications(wi7, "CONTRIBUTION_REFUNDED", userAId) == 0));
            check("18. Concurrency WI7 cancel vs contribute is consistent", c18.ok() && dbConsistent18);
            long wi8 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            ContributionHandler handler = new ContributionHandler();
            String key8a = UUID.randomUUID().toString();
            String key8b = UUID.randomUUID().toString();

            check("19. handler supports CONTRIBUTION_ADD only",
                    handler.supports("CONTRIBUTION_ADD") && !handler.supports("CONTRIBUTION_REMOVE"));
            check("19. handler unknown action",
                    "UNKNOWN_ACTION:NOPE".equals(handler.handle(userAId, "NOPE", "{}")));

            checkHandlerError("19. handler empty payload",
                    handler.handle(userAId, "CONTRIBUTION_ADD", ""), "VALIDATION");
            checkHandlerError("19. handler malformed JSON",
                    handler.handle(userAId, "CONTRIBUTION_ADD", "{bad"), "VALIDATION");
            checkHandlerError("19. handler JSON array",
                    handler.handle(userAId, "CONTRIBUTION_ADD", "[]"), "VALIDATION");
            checkHandlerError("19. handler empty object",
                    handler.handle(userAId, "CONTRIBUTION_ADD", "{}"), "VALIDATION");
            checkHandlerError("19. handler wishItemId text",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":\"abc\",\"amount\":\"10.00\",\"requestKey\":\"" + key8a + "\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler wishItemId decimal",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":1.5,\"amount\":\"10.00\",\"requestKey\":\"" + key8a + "\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler wishItemId boolean",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":true,\"amount\":\"10.00\",\"requestKey\":\"" + key8a + "\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler amount invalid",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(wi8, "abc", key8a)),
                    "VALIDATION");
            checkHandlerError("19. handler requestKey invalid",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(wi8, "10.00", "bad")),
                    "VALIDATION");
            checkHandlerError("19. handler missing requestKey",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":" + wi8 + ",\"amount\":\"10.00\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler unauthenticated",
                    handler.handle(0, "CONTRIBUTION_ADD", contributionPayload(wi8, "10.00", key8a)),
                    "UNAUTHENTICATED");
            checkHandlerError("19. handler missing wish item",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(999999999L, "10.00", key8a)),
                    "NOT_FOUND");
            checkHandlerError("19. handler owner contributes",
                    handler.handle(ownerId, "CONTRIBUTION_ADD", contributionPayload(wi8, "10.00", key8a)),
                    "CONFLICT");
            checkHandlerError("19. handler exceeds remaining",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(wi8, "1500.00", key8a)),
                    "AMOUNT_EXCEEDS_REMAINING");
            check("19. DB WI8 no contributions after invalid attempts",
                    countContributions(wi8, "ACTIVE") == 0);

            JsonObject h1 = parseJson(handler.handle(userAId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "300.00", key8a)));
            check("19. handler A 300 on WI8 ok",
                    h1.get("ok").getAsBoolean()
                    && "300.00".equals(h1.get("raised").getAsString())
                    && "700.00".equals(h1.get("remaining").getAsString())
                    && !h1.get("completed").getAsBoolean());

            JsonObject h2 = parseJson(handler.handle(userAId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "300.00", key8a)));
            check("19. handler replay K8a ok & same amounts",
                    h2.get("ok").getAsBoolean()
                    && "300.00".equals(h2.get("raised").getAsString())
                    && "700.00".equals(h2.get("remaining").getAsString())
                    && !h2.get("completed").getAsBoolean()
                    && countContributions(wi8, "ACTIVE") == 1);

            JsonObject h3 = parseJson(handler.handle(userBId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "700.00", key8b)));
            check("19. handler B 700 completes WI8",
                    h3.get("ok").getAsBoolean()
                    && "1000.00".equals(h3.get("raised").getAsString())
                    && "0.00".equals(h3.get("remaining").getAsString())
                    && h3.get("completed").getAsBoolean()
                    && "COMPLETED".equals(getWishStatus(wi8)));

            checkHandlerError("19. handler new key after completion",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            contributionPayload(wi8, "10.00", UUID.randomUUID().toString())),
                    "CONFLICT");

            JsonObject h4 = parseJson(handler.handle(userBId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "700.00", key8b)));
            check("19. handler replay after completion ok & completed=true",
                    h4.get("ok").getAsBoolean()
                    && "1000.00".equals(h4.get("raised").getAsString())
                    && "0.00".equals(h4.get("remaining").getAsString())
                    && h4.get("completed").getAsBoolean());

            check("19. DB WI8 notifications GIFT_FUNDED=2 & GIFT_RECEIVED=1",
                    countNotifications(wi8, "GIFT_FUNDED", null) == 2
                    && countNotifications(wi8, "GIFT_RECEIVED", ownerId) == 1);
            check("19. DB WI8 GIFT_CONTRIBUTION = 1 for A (from B)",
                    countNotifications(wi8, "GIFT_CONTRIBUTION", userAId) == 1
                    && countNotifications(wi8, "GIFT_CONTRIBUTION", userBId) == 0);

            long wi9 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            String key9a = UUID.randomUUID().toString();
            String key9b = UUID.randomUUID().toString();
            String key9c = UUID.randomUUID().toString();
            ContributionResult r9a = service.contribute(userAId, wi9, "100.00", key9a);
            check("20. WI9 A 100 ok", r9a.ok() && !r9a.completed());
            check("20. WI9 first contributor gets no GIFT_CONTRIBUTION",
                    countNotifications(wi9, "GIFT_CONTRIBUTION", null) == 0);
            ContributionResult r9a2 = service.contribute(userAId, wi9, "100.00", UUID.randomUUID().toString());
            check("20. WI9 A contributes again: still no GIFT_CONTRIBUTION",
                    r9a2.ok() && countNotifications(wi9, "GIFT_CONTRIBUTION", null) == 0);
            ContributionResult r9b = service.contribute(userBId, wi9, "100.00", key9b);
            check("20. WI9 B 100 notifies only A",
                    r9b.ok()
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", userAId) == 1
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", userBId) == 0
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", userCId) == 0);
            ContributionResult r9c = service.contribute(userCId, wi9, "100.00", key9c);
            check("20. WI9 C 100 notifies A and B (not C or owner)",
                    r9c.ok()
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", userAId) == 2
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", userBId) == 1
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", userCId) == 0
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", ownerId) == 0
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", null) == 3);
            check("20. WI9 GIFT_CONTRIBUTION actors: A from B and C, B from C",
                    countDistinctActors(wi9, "GIFT_CONTRIBUTION", userAId) == 2
                    && countDistinctActors(wi9, "GIFT_CONTRIBUTION", userBId) == 1
                    && countNotificationsFromActor(wi9, "GIFT_CONTRIBUTION", userBId, userCId) == 1
                    && countNotificationsFromActor(wi9, "GIFT_CONTRIBUTION", userAId, userBId) == 1
                    && countNotificationsFromActor(wi9, "GIFT_CONTRIBUTION", userAId, userCId) == 1);
            ContributionResult r9cReplay = service.contribute(userCId, wi9, "100.00", key9c);
            check("20. WI9 replay C key adds no notifications",
                    r9cReplay.ok()
                    && countNotifications(wi9, "GIFT_CONTRIBUTION", null) == 3);

        } finally {
            cleanup();
            Database.stop();
        }

        if (failures > 0) {
            System.out.println("FAILED: " + failures + " check(s) failed.");
            System.exit(1);
        } else {
            System.out.println("ALL CHECKS PASSED!");
        }
    }

    @FunctionalInterface
    private interface Task {

        ContributionResult run();
    }

    private static ContributionResult[] runConcurrent(Task t1, Task t2) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch go = new CountDownLatch(1);
        try {
            Future<ContributionResult> f1 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t1.run();
            });
            Future<ContributionResult> f2 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t2.run();
            });
            ready.await();
            go.countDown();
            return new ContributionResult[]{f1.get(), f2.get()};
        } finally {
            pool.shutdown();
        }
    }

    private static void check(String name, boolean passed) {
        if (passed) {
            System.out.println("[PASS] " + name);
        } else {
            failures++;
            System.out.println("[FAIL] " + name);
        }
    }

    private static void checkError(String name, ContributionResult result, String expectedCode) {
        boolean passed = !result.ok() && expectedCode.equals(result.errorCode());
        if (!passed) {
            System.out.println("  -> got ok=" + result.ok() + ", errorCode=" + result.errorCode()
                    + ", message=" + result.message());
        }
        check(name, passed);
    }

    private static boolean eq(BigDecimal actual, String expected) {
        return actual != null && actual.compareTo(new BigDecimal(expected)) == 0;
    }

    private static void cleanup() {
        try (Connection conn = Database.getConnection()) {
            String userEmails = "'" + OWNER_EMAIL + "','" + USER_A_EMAIL + "','"
                    + USER_B_EMAIL + "','" + USER_C_EMAIL + "'";

            try (Statement st = conn.createStatement()) {
                st.executeUpdate(
                        "DELETE FROM notification "
                        + "WHERE wish_item_id IN (SELECT wi.wish_item_id FROM wish_item wi "
                        + "                       JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                        + "                       JOIN user_app u ON u.user_id = wl.owner_id "
                        + "                       WHERE u.email IN (" + userEmails + ")) "
                        + "   OR recipient_id IN (SELECT user_id FROM user_app WHERE email IN (" + userEmails + ")) "
                        + "   OR actor_id     IN (SELECT user_id FROM user_app WHERE email IN (" + userEmails + "))"
                );

                st.executeUpdate(
                        "DELETE FROM contribution WHERE wish_item_id IN ("
                        + "SELECT wi.wish_item_id FROM wish_item wi "
                        + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                        + "JOIN user_app u ON u.user_id = wl.owner_id "
                        + "WHERE u.email IN (" + userEmails + "))"
                        + " OR contributor_id IN (SELECT user_id FROM user_app WHERE email IN (" + userEmails + "))"
                );
                st.executeUpdate(
                        "DELETE FROM wish_item WHERE wish_list_id IN ("
                        + "SELECT wl.wish_list_id FROM wish_list wl "
                        + "JOIN user_app u ON u.user_id = wl.owner_id "
                        + "WHERE u.email IN (" + userEmails + "))"
                );
                st.executeUpdate(
                        "DELETE FROM wish_list WHERE owner_id IN ("
                        + "SELECT user_id FROM user_app WHERE email IN (" + userEmails + "))"
                );
                st.executeUpdate(
                        "DELETE FROM catalog_item WHERE name = '" + CATALOG_ITEM_NAME + "'"
                );
                st.executeUpdate(
                        "DELETE FROM user_app WHERE email IN (" + userEmails + ")"
                );
            }
        } catch (SQLException e) {
            System.err.println("Cleanup error: " + e.getMessage());
        }
    }

    private static long insertUser(String email, String displayName) throws SQLException {
        String sql = "INSERT INTO user_app (email, password, display_name) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, email);
            ps.setString(2, "0".repeat(60));
            ps.setString(3, displayName);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long insertCatalogItem(String name, BigDecimal price) throws SQLException {
        String sql = "INSERT INTO catalog_item (name, price) VALUES (?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setBigDecimal(2, price);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long insertWishList(long ownerId, String title) throws SQLException {
        String sql = "INSERT INTO wish_list (owner_id, title) VALUES (?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, ownerId);
            ps.setString(2, title);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long insertWishItem(long wishListId, long itemId, BigDecimal targetPrice) throws SQLException {
        String sql = "INSERT INTO wish_item (wish_list_id, item_id, target_price, status) "
                + "VALUES (?, ?, ?, 'ACTIVE')";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, wishListId);
            ps.setLong(2, itemId);
            ps.setBigDecimal(3, targetPrice);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long readGeneratedId(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
            throw new SQLException("No generated key returned.");
        }
    }

    private static int countContributions(long wishItemId, String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM contribution WHERE wish_item_id = ? AND status = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            ps.setString(2, status);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static BigDecimal sumActive(long wishItemId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM contribution WHERE wish_item_id = ? AND status = 'ACTIVE'";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getBigDecimal(1) : BigDecimal.ZERO;
            }
        }
    }

    private static String getWishStatus(long wishItemId) throws SQLException {
        String sql = "SELECT status FROM wish_item WHERE wish_item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("status") : null;
            }
        }
    }

    private static boolean isWishCompleted(long wishItemId) throws SQLException {
        String sql = "SELECT status, completed_at FROM wish_item WHERE wish_item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next()
                        && "COMPLETED".equals(rs.getString("status"))
                        && rs.getTimestamp("completed_at") != null;
            }
        }
    }

    private static int countNotifications(long wishItemId, String type, Long recipientId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notification WHERE wish_item_id = ? "
                + (type != null ? "AND type = ? " : "")
                + (recipientId != null ? "AND recipient_id = ?" : "");
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            int idx = 1;
            ps.setLong(idx++, wishItemId);
            if (type != null) {
                ps.setString(idx++, type);
            }
            if (recipientId != null) {
                ps.setLong(idx, recipientId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static int countDistinctActors(long wishItemId, String type, long recipientId) throws SQLException {
        String sql = "SELECT COUNT(DISTINCT actor_id) FROM notification "
                + "WHERE wish_item_id = ? AND type = ? AND recipient_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            ps.setString(2, type);
            ps.setLong(3, recipientId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static int countNotificationsFromActor(long wishItemId, String type,
            long recipientId, long actorId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notification "
                + "WHERE wish_item_id = ? AND type = ? AND recipient_id = ? AND actor_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            ps.setString(2, type);
            ps.setLong(3, recipientId);
            ps.setLong(4, actorId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static void checkError(String name, CancelResult result, String expectedCode) {
        boolean passed = !result.ok() && expectedCode.equals(result.errorCode());
        if (!passed) {
            System.out.println("  -> got ok=" + result.ok() + ", errorCode=" + result.errorCode()
                    + ", message=" + result.message());
        }
        check(name, passed);
    }

    private static <A, B> Object[] runBoth(Callable<A> t1, Callable<B> t2) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch go = new CountDownLatch(1);
        try {
            Future<A> f1 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t1.call();
            });
            Future<B> f2 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t2.call();
            });
            ready.await();
            go.countDown();
            return new Object[]{f1.get(), f2.get()};
        } finally {
            pool.shutdown();
        }
    }

    private static JsonObject parseJson(String response) {
        return JsonParser.parseString(response).getAsJsonObject();
    }

    private static String contributionPayload(long wishItemId, String amount, String requestKey) {
        JsonObject payload = new JsonObject();
        payload.addProperty("wishItemId", wishItemId);
        payload.addProperty("amount", amount);
        payload.addProperty("requestKey", requestKey);
        return payload.toString();
    }

    private static void checkHandlerError(String name, String response, String expectedCode) {
        JsonObject out = parseJson(response);
        boolean passed = out.has("ok") && !out.get("ok").getAsBoolean()
                && out.has("errorCode") && expectedCode.equals(out.get("errorCode").getAsString());
        if (!passed) {
            System.out.println("  -> got " + response);
        }
        check(name, passed);
    }

}
