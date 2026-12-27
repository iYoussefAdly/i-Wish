package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.audio.Sound;
import com.mycompany.iwishclient.contribution.ContributionResponse;
import com.mycompany.iwishclient.contribution.ContributionService;
import com.mycompany.iwishclient.feature.catalog.CatalogClientService;
import com.mycompany.iwishclient.feature.catalog.WishCards;
import com.mycompany.iwishclient.feature.wishlist.WishListService;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class FriendWishListController {

    private static final double CARD_WIDTH = 280.0;
    private static final double CARD_HEAD_HEIGHT = 104.0;
    private static final double CARD_HEAD_ARC = 32.0;
    private static final double CARD_BAR_WIDTH = 252.0;
    private static final double DIALOG_BAR_WIDTH = 430.0;
    private static final BigDecimal FIFTY = BigDecimal.valueOf(50);
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    @FXML
    private FlowPane wishCards;
    @FXML
    private Label messageLabel;

    /* ---- Chip in dialog ---- */
    @FXML
    private StackPane chipDialogLayer;
    @FXML
    private Label chipDialogIcon;
    @FXML
    private Label chipDialogTitle;
    @FXML
    private Label chipDialogSubtitle;
    @FXML
    private Label chipDialogNotice;

    @FXML
    private HBox chipDialogProgress;
    @FXML
    private Label chipDialogStatus;

    @FXML
    private TextField chipAmountField;
    @FXML
    private Label chipAmountError;

    @FXML
    private Button chipPreset50;
    @FXML
    private Button chipPreset100;
    @FXML
    private Button chipPayRest;
    @FXML
    private Button chipConfirmButton;

    private final WishListService wishListService = new WishListService();
    private final ContributionService contributionService = new ContributionService();
    private final CatalogClientService catalogService = new CatalogClientService();
    private final ChangeListener<Number> onChanged = (obs, old, value) -> {
        if (this.friendId > 0) {
            load(false);
        }
    };
    private final List<Wish> wishes = new ArrayList<>();
    private Wish activeWish;
    private long friendId;
    private String friendName = "your friend";

    private static final class Wish {

        final long wishItemId;
        final String title;
        final String icon;
        final BigDecimal targetPrice;
        BigDecimal raised;
        BigDecimal remaining;
        final HBox fillBox;
        final Label status;
        final Region bow;
        final Button chipButton;
        final Label mineLabel = new Label();
        BigDecimal mine = BigDecimal.ZERO;

        Wish(long wishItemId, String title, String icon, BigDecimal targetPrice,
                BigDecimal raised, BigDecimal remaining,
                HBox fillBox, Label status, Region bow, Button chipButton) {
            this.wishItemId = wishItemId;
            this.title = title;
            this.icon = icon;
            this.targetPrice = targetPrice == null ? BigDecimal.ZERO : targetPrice;
            this.raised = raised == null ? BigDecimal.ZERO : raised;
            this.remaining = remaining == null ? BigDecimal.ZERO : remaining;
            this.fillBox = fillBox;
            this.status = status;
            this.bow = bow;
            this.chipButton = chipButton;
        }

        boolean isComplete() {
            return remaining.compareTo(BigDecimal.ZERO) <= 0;
        }
    }

    @FXML
    private void initialize() {
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        hideMessage();
        chipAmountField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null && !newValue.matches("\\d*(\\.\\d{0,2})?")) {
                chipAmountField.setText(oldValue == null ? "" : oldValue);
                return;
            }
            validateAmount();
        });
    }

    public void setFriend(long friendId, String friendName) {
        this.friendId = friendId;
        this.friendName = (friendName == null || friendName.isBlank()) ? "your friend" : friendName.trim();
        load(true);
    }

    private void load() {
        load(false);
    }

    private void load(boolean playSound) {
        wishes.clear();
        wishCards.getChildren().clear();
        hideMessage();

        WishListService.FriendWishList list = wishListService.getFriendList(friendId);
        if (list == null) {
            Sound.stopFriendWishlist();
            showMessage("This friend doesn't have a wish list yet.");
            return;
        }
        if (list.displayName() != null && !list.displayName().isBlank()) {
            this.friendName = list.displayName();
        }

        List<WishListService.WishItem> items = wishListService.getFriendItems(friendId);
        if (items.isEmpty()) {
            Sound.stopFriendWishlist();
            showMessage("No wishes on " + this.friendName + "'s list yet.");
            return;
        }
        if (playSound) {
            Sound.friendWishlistOpened();
        }
        for (WishListService.WishItem item : items) {
            wishCards.getChildren().add(buildCard(item));
        }
    }

    private VBox buildCard(WishListService.WishItem item) {
        String iconText = iconFor(item.name());

        StackPane head = new StackPane();
        head.getStyleClass().addAll("wish-card-head", headColorFor(item.category()));
        Image picture = catalogService.picture(item.itemId());
        if (picture == null || picture.isError()
                || picture.getWidth() <= 0 || picture.getHeight() <= 0) {
            picture = WishCards.bundledPicture(catalogService.find(item.itemId()));
        }
        if (picture != null) {
            ImageView view = new ImageView(picture);
            WishCards.fill(view, picture, CARD_WIDTH - 2, CARD_HEAD_HEIGHT, CARD_HEAD_ARC);
            head.getChildren().add(view);
        } else {
            Label iconLabel = new Label(iconText);
            iconLabel.getStyleClass().add("wish-card-icon");
            head.getChildren().add(iconLabel);
        }
        head.setMinHeight(CARD_HEAD_HEIGHT);
        head.setPrefHeight(CARD_HEAD_HEIGHT);
        head.setMaxHeight(CARD_HEAD_HEIGHT);

        VBox body = new VBox(7);
        body.getStyleClass().add("wish-card-body");

        Label titleLabel = new Label(item.name());
        titleLabel.getStyleClass().add("wish-card-title");

        Label priceLabel = new Label(formatAmount(item.targetPrice()) + " EGP");
        priceLabel.getStyleClass().add("wish-card-price");

        StackPane progressArea = new StackPane();
        progressArea.setAlignment(Pos.CENTER_LEFT);
        progressArea.setMinHeight(24);
        progressArea.setPrefHeight(24);
        progressArea.setMaxHeight(24);

        Region track = new Region();
        track.getStyleClass().add("progress-track");
        track.setPrefHeight(8);
        track.setMaxHeight(8);
        track.setMaxWidth(Double.MAX_VALUE);

        HBox fillBox = new HBox();
        fillBox.setAlignment(Pos.CENTER_LEFT);
        fillBox.setMaxWidth(Double.MAX_VALUE);
        Region fill = new Region();
        fill.getStyleClass().add("progress-fill");
        fill.setPrefHeight(8);
        fill.setMaxHeight(8);
        HBox.setHgrow(fill, Priority.ALWAYS);
        fillBox.getChildren().add(fill);
        StackPane.setAlignment(fillBox, Pos.CENTER_LEFT);

        Region bow = new Region();
        bow.getStyleClass().addAll("ribbon-bow", "ribbon-bow-track");
        bow.setPrefSize(24, 20);
        bow.setMinSize(24, 20);
        bow.setMaxSize(24, 20);
        StackPane.setAlignment(bow, Pos.CENTER_RIGHT);

        progressArea.getChildren().addAll(track, fillBox, bow);

        Label statusLabel = new Label();
        statusLabel.getStyleClass().add("wish-card-status");

        HBox actions = new HBox(8);
        Button chip = new Button("Chip in");
        chip.getStyleClass().add("button-accent");
        chip.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(chip, Priority.ALWAYS);

        actions.getChildren().add(chip);

        Wish wish = new Wish(
                item.wishItemId(),
                item.name(),
                iconText,
                item.targetPrice(),
                item.raised(),
                item.remaining(),
                fillBox,
                statusLabel,
                bow,
                chip
        );
        wish.mine = item.mine();
        wish.mineLabel.getStyleClass().add("wish-card-mine");
        wishes.add(wish);
        chip.setOnAction(e -> openChipIn(wish));

        body.getChildren().addAll(titleLabel, priceLabel, progressArea, statusLabel, actions);
        VBox card = new VBox(head, body);
        card.getStyleClass().add("wish-card");

        updateWishCard(wish);
        return card;
    }

    private static String headColorFor(String category) {
        if (category == null) {
            return "wish-head-sun";
        }
        return switch (category) {
            case "Electronics" ->
                "wish-head-sky";
            case "Fashion" ->
                "wish-head-pink";
            case "Home" ->
                "wish-head-sun";
            case "Games" ->
                "wish-head-lilac";
            case "Art" ->
                "wish-head-pink";
            default ->
                "wish-head-sun";
        };
    }

    private static String iconFor(String name) {
        if (name == null) {
            return "🎁";
        }
        String lower = name.toLowerCase(Locale.ROOT);
        if (lower.contains("lamp")) {
            return "💡";
        }
        if (lower.contains("camera")) {
            return "📷";
        }
        if (lower.contains("game") || lower.contains("board")) {
            return "🎲";
        }
        if (lower.contains("backpack") || lower.contains("bag")) {
            return "🎒";
        }
        if (lower.contains("headphone")) {
            return "🎧";
        }
        if (lower.contains("keyboard")) {
            return "⌨️";
        }
        if (lower.contains("book") || lower.contains("reader")) {
            return "📖";
        }
        if (lower.contains("watch")) {
            return "⌚";
        }
        if (lower.contains("coffee")) {
            return "☕";
        }
        if (lower.contains("watercolour") || lower.contains("art")) {
            return "🎨";
        }
        return "🎁";
    }

    @FXML
    private void setAmount50() {
        setAmount("50");
    }

    @FXML
    private void setAmount100() {
        setAmount("100");
    }

    @FXML
    private void payRest() {
        if (activeWish != null && activeWish.remaining.compareTo(BigDecimal.ZERO) > 0) {
            setAmount(activeWish.remaining.stripTrailingZeros().toPlainString());
        }
    }

    @FXML
    private void closeChipDialog() {
        chipDialogLayer.setVisible(false);
        chipDialogLayer.setManaged(false);
        activeWish = null;
    }

    @FXML
    private void confirmChipIn() {
        if (activeWish == null || chipConfirmButton.isDisable()) {
            return;
        }
        BigDecimal amount = parseAmount(chipAmountField.getText());
        if (amount.signum() <= 0 || amount.compareTo(activeWish.remaining) > 0) {
            return;
        }

        Wish wish = activeWish;
        ContributionResponse response = contributionService.contribute(wish.wishItemId, amount.toPlainString());

        if (!response.ok()) {
            validateAmount();
            String message = (response.message() == null || response.message().isBlank())
                    ? "Could not send your contribution. Please try again."
                    : response.message();
            load(); // someone else may have paid in the meantime
            showAmountError(message);
            return;
        }
        wish.mine = wish.mine.add(amount);
        wish.raised = response.raised();
        wish.remaining = response.remaining();
        updateWishCard(wish);
        Sound.chipInSent();

        closeChipDialog();
    }

    private void openChipIn(Wish wish) {
        activeWish = wish;
        BigDecimal remaining = wish.remaining;

        chipDialogIcon.setText(wish.icon);
        chipDialogTitle.setText("Chip in for " + wish.title);
        chipDialogSubtitle.setText("For " + friendName + ", " + formatAmount(wish.targetPrice) + " EGP"
                + (wish.mine.signum() > 0 ? "\nYou already paid " + formatAmount(wish.mine) + " EGP" : ""));
        if (chipDialogNotice != null) {
            chipDialogNotice.setText(friendName + " sees nothing until it's fully paid, and never the amounts.");
        }

        updateDialogProgress();

        boolean hasRemaining = remaining.compareTo(BigDecimal.ZERO) > 0;
        boolean has50 = remaining.compareTo(FIFTY) >= 0;
        boolean has100 = remaining.compareTo(HUNDRED) >= 0;

        chipPayRest.setText("Pay the rest: " + formatAmount(remaining));
        chipPayRest.setVisible(hasRemaining);
        chipPayRest.setManaged(hasRemaining);
        chipPreset50.setVisible(has50);
        chipPreset50.setManaged(has50);
        chipPreset100.setVisible(has100);
        chipPreset100.setManaged(has100);

        setAmount(remaining.min(HUNDRED).stripTrailingZeros().toPlainString());
        validateAmount();

        chipDialogLayer.setVisible(true);
        chipDialogLayer.setManaged(true);
        chipAmountField.requestFocus();
        chipAmountField.selectAll();
    }

    private void setAmount(String value) {
        chipAmountField.setText(value);
        chipAmountField.positionCaret(chipAmountField.getText().length());
    }

    private void validateAmount() {
        if (activeWish == null) {
            return;
        }
        String text = chipAmountField.getText() == null ? "" : chipAmountField.getText().trim();
        BigDecimal amount = parseAmount(text);
        boolean tooMuch = amount.compareTo(activeWish.remaining) > 0;
        boolean valid = amount.signum() > 0 && !tooMuch;

        if (tooMuch) {
            showAmountError("Only " + formatAmount(activeWish.remaining)
                    + " EGP is left. Lower the amount to pay the rest.");
        } else {
            hideAmountError();
        }

        chipConfirmButton.setDisable(!valid);
        chipConfirmButton.setText(valid ? "Chip in " + formatAmount(amount) + " EGP" : "Chip in");
    }

    private void showAmountError(String message) {
        chipAmountError.setText(message);
        chipAmountError.setVisible(true);
        chipAmountError.setManaged(true);
        addStyleClass(chipAmountField, "field-error");
    }

    private void hideAmountError() {
        chipAmountError.setVisible(false);
        chipAmountError.setManaged(false);
        chipAmountField.getStyleClass().remove("field-error");
    }

    private void showMessage(String message) {
        if (messageLabel != null) {
            messageLabel.setText(message);
            messageLabel.setVisible(true);
            messageLabel.setManaged(true);
        }
    }

    private void hideMessage() {
        if (messageLabel != null) {
            messageLabel.setVisible(false);
            messageLabel.setManaged(false);
        }
    }

    private void updateDialogProgress() {
        if (activeWish == null) {
            return;
        }
        Wish wish = activeWish;
        double ratio = wish.targetPrice.signum() == 0
                ? 0
                : wish.raised.doubleValue() / wish.targetPrice.doubleValue();
        double width = DIALOG_BAR_WIDTH * Math.max(0, Math.min(1, ratio));
        chipDialogProgress.setPrefWidth(width);
        chipDialogProgress.setMaxWidth(width);
        boolean started = wish.raised.compareTo(BigDecimal.ZERO) > 0;
        chipDialogProgress.setVisible(started);
        chipDialogProgress.setManaged(started);

        if (wish.isComplete()) {
            chipDialogStatus.setText("Paid in full");
        } else if (!started) {
            chipDialogStatus.setText("Be the first to chip in");
        } else {
            chipDialogStatus.setText(formatAmount(wish.raised) + " paid, "
                    + formatAmount(wish.remaining) + " to go");
        }
    }

    private void updateWishCard(Wish wish) {
        double ratio = wish.targetPrice.signum() == 0
                ? 0
                : wish.raised.doubleValue() / wish.targetPrice.doubleValue();
        double width = CARD_BAR_WIDTH * Math.max(0, Math.min(1, ratio));
        wish.fillBox.setPrefWidth(width);
        wish.fillBox.setMaxWidth(width);
        boolean started = wish.raised.compareTo(BigDecimal.ZERO) > 0;
        wish.fillBox.setVisible(started);
        wish.fillBox.setManaged(started);

        if (wish.isComplete()) {
            wish.status.setText("Paid in full");
            addStyleClass(wish.status, "wish-card-status-done");
            addStyleClass(wish.bow, "ribbon-bow-done");
            wish.chipButton.setText("Fully paid");
            wish.chipButton.setDisable(true);
            wish.chipButton.getStyleClass().remove("button-accent");
            addStyleClass(wish.chipButton, "button-secondary");
        } else if (!started) {
            wish.status.setText("Be the first to chip in");
            wish.status.getStyleClass().remove("wish-card-status-done");
            wish.bow.getStyleClass().remove("ribbon-bow-done");
            wish.chipButton.setText("Chip in");
            wish.chipButton.setDisable(false);
        } else {
            wish.status.setText(formatAmount(wish.raised) + " paid, "
                    + formatAmount(wish.remaining) + " to go");
            wish.status.getStyleClass().remove("wish-card-status-done");
            wish.bow.getStyleClass().remove("ribbon-bow-done");
            wish.chipButton.setText("Chip in");
            wish.chipButton.setDisable(false);
        }
        showMine(wish);
    }

    private static void addStyleClass(Node node, String styleClass) {
        if (!node.getStyleClass().contains(styleClass)) {
            node.getStyleClass().add(styleClass);
        }
    }

    private static BigDecimal parseAmount(String text) {
        if (text == null || text.isBlank() || text.equals(".")) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(text.trim());
        } catch (NumberFormatException ex) {
            return BigDecimal.ZERO;
        }
    }

    private static String formatAmount(BigDecimal amount) {
        return new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.US)).format(amount);
    }

    /**
     * Tells me whether I already paid for this wish, and how much.
     */
    private void showMine(Wish wish) {
        boolean paid = wish.mine.signum() > 0;
        wish.mineLabel.setText(paid ? "✓ You paid " + formatAmount(wish.mine) + " EGP" : "");
        wish.mineLabel.setVisible(paid);
        wish.mineLabel.setManaged(paid);
        if (!wish.isComplete()) {
            wish.chipButton.setText(paid ? "Chip in again" : "Chip in");
        }
    }
}
