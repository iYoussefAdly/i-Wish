package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.contribution.ContributionResponse;
import com.mycompany.iwishclient.contribution.ContributionService;
import com.mycompany.iwishclient.feature.catalog.CatalogClientService;
import com.mycompany.iwishclient.feature.wishlist.WishListService;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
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

    private static final double CARD_BAR_WIDTH = 252.0;
    private static final double DIALOG_BAR_WIDTH = 430.0;
    private static final String[] HEAD_STYLES = {
        "wish-head-sun", "wish-head-sky", "wish-head-lilac", "wish-head-pink"};

    @FXML private FlowPane wishCards;
    @FXML private Label emptyLabel;

    /* ---- Chip in dialog ---- */
    @FXML private StackPane chipDialogLayer;
    @FXML private Label chipDialogIcon;
    @FXML private Label chipDialogTitle;
    @FXML private Label chipDialogSubtitle;
    @FXML private HBox chipDialogProgress;
    @FXML private Label chipDialogStatus;
    @FXML private Label chipNotice;
    @FXML private TextField chipAmountField;
    @FXML private Label chipAmountError;
    @FXML private Button chipPreset50;
    @FXML private Button chipPreset100;
    @FXML private Button chipPayRest;
    @FXML private Button chipConfirmButton;

    private final ContributionService contributionService = new ContributionService();
    private final WishListService wishListService = new WishListService();
    private final CatalogClientService catalogService = new CatalogClientService();
    private long friendId;
    private String friendName = "";
    private WishListService.WishItem activeWish;
    private Consumer<String> onWishCompleted;
private final ChangeListener<Number> onChanged = (obs, old, value) -> load();
    public void setOnWishCompleted(Consumer<String> onWishCompleted) {
        this.onWishCompleted = onWishCompleted;
    }

    public void showFriend(long friendId, String name) {
        this.friendId = friendId;
        this.friendName = name;
        chipNotice.setText(name + " sees nothing until it's fully paid, and never the amounts.");
        load();
    }

    @FXML
    private void initialize()
    {
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        chipAmountField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null && !newValue.matches("\\d*(\\.\\d{0,2})?")) {
                chipAmountField.setText(oldValue == null ? "" : oldValue);
                return;
            }
            validateAmount();
        });
    }

    private void load() {
        wishCards.getChildren().clear();
        WishListService.FriendWishList list = wishListService.getFriendList(friendId);
        if (list == null) {
            showEmpty("No wish list to show for " + friendName
                    + " yet. If you expected one, check your connection.");
            return;
        }
        List<WishListService.WishItem> items = wishListService.getFriendItems(friendId);
        if (items.isEmpty()) {
            showEmpty(friendName + " has no wishes to show yet.");
            return;
        }
        showEmpty(null);
        for (WishListService.WishItem item : items) {
            wishCards.getChildren().add(card(item));
        }
    }

    private void showEmpty(String message) {
        boolean visible = message != null;
        emptyLabel.setText(visible ? message : "");
        emptyLabel.setVisible(visible);
        emptyLabel.setManaged(visible);
    }

    private VBox card(WishListService.WishItem item) {
        Image picture = catalogService.picture(item.itemId());
        Node icon;
        if (picture != null) {
            ImageView view = new ImageView(picture);
            view.setFitWidth(120);
            view.setFitHeight(80);
            view.setPreserveRatio(true);
            icon = view;
        } else {
            icon = styled(new Label("\uD83C\uDF81"), "wish-card-icon");
        }
        StackPane head = styled(new StackPane(icon), "wish-card-head",
                HEAD_STYLES[(int) (item.itemId() % HEAD_STYLES.length)]);
        head.setMinHeight(104);
        head.setPrefHeight(104);
        head.setMaxHeight(104);

        boolean done = item.remaining().signum() <= 0;

        Region track = styled(new Region(), "progress-track");
        track.setMinHeight(8);
        track.setMaxSize(Double.MAX_VALUE, 8);
        Region fill = styled(new Region(), "progress-fill");
        fill.setMinHeight(8);
        fill.setMaxHeight(8);
        HBox.setHgrow(fill, Priority.ALWAYS);
        HBox fillBox = new HBox(fill);
        fillBox.setAlignment(Pos.CENTER_LEFT);
        double width = CARD_BAR_WIDTH * ratio(item);
        fillBox.setPrefWidth(width);
        fillBox.setMaxWidth(width);
        fillBox.setVisible(item.raised().signum() > 0);
        Region bow = styled(new Region(), "ribbon-bow", "ribbon-bow-track");
        bow.setMinSize(24, 20);
        bow.setMaxSize(24, 20);
        StackPane bar = new StackPane(track, fillBox, bow);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setMinHeight(24);
        StackPane.setAlignment(fillBox, Pos.CENTER_LEFT);
        StackPane.setAlignment(bow, Pos.CENTER_RIGHT);

        Label status = styled(new Label(statusText(item)), "wish-card-status");
        Button chip = new Button(done ? "Fully paid" : "Chip in");
        chip.getStyleClass().add(done ? "button-secondary" : "button-accent");
        chip.setDisable(done);
        chip.setOnAction(e -> openChipIn(item));
        if (done) {
            status.getStyleClass().add("wish-card-status-done");
            bow.getStyleClass().add("ribbon-bow-done");
        }
        Button secretChat = styled(new Button("Secret chat"), "button-secondary");
        for (Button button : new Button[]{chip, secretChat}) {
            button.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(button, Priority.ALWAYS);
        }

        VBox body = styled(new VBox(7,
                styled(new Label(item.name()), "wish-card-title"),
                styled(new Label(formatAmount(item.targetPrice()) + " EGP"), "wish-card-price"),
                bar, status, new HBox(8, chip, secretChat)), "wish-card-body");
        VBox card = styled(new VBox(head, body), "wish-card");
        card.setPrefWidth(280);
        card.setMaxWidth(280);
        return card;
    }

    private static <T extends Node> T styled(T node, String... classes) {
        node.getStyleClass().addAll(classes);
        return node;
    }

    private static double ratio(WishListService.WishItem item) {
        return item.targetPrice().signum() <= 0 ? 0
                : Math.min(1, item.raised().doubleValue() / item.targetPrice().doubleValue());
    }

    private static String statusText(WishListService.WishItem item) {
        if (item.remaining().signum() <= 0) {
            return "Paid in full";
        }
        if (item.raised().signum() == 0) {
            return "Be the first to chip in";
        }
        return formatAmount(item.raised()) + " paid, " + formatAmount(item.remaining()) + " to go";
    }

    @FXML
    private void setAmount50() {
        setAmount(BigDecimal.valueOf(50));
    }

    @FXML
    private void setAmount100() {
        setAmount(BigDecimal.valueOf(100));
    }

    @FXML
    private void payRest() {
        if (activeWish != null) {
            setAmount(activeWish.remaining());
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
        WishListService.WishItem wish = activeWish;
        ContributionResponse response = contributionService.contribute(
                wish.wishItemId(), amount.toPlainString());

        if (!response.ok()) {
            String message = (response.message() == null || response.message().isBlank())
                    ? "Could not send your contribution. Please try again."
                    : response.message();
            load(); // someone else may have paid in the meantime
            showAmountError(message);
            return;
        }

        closeChipDialog();
        load();
        if (response.completed() && onWishCompleted != null) {
            onWishCompleted.accept(wish.name());
        }
    }

    private void openChipIn(WishListService.WishItem wish) {
        activeWish = wish;
        BigDecimal remaining = wish.remaining();

        chipDialogIcon.setText("\uD83C\uDF81");
        chipDialogTitle.setText("Chip in for the " + wish.name());
        chipDialogSubtitle.setText("For " + friendName + ", " + formatAmount(wish.targetPrice()) + " EGP");

        double width = DIALOG_BAR_WIDTH * ratio(wish);
        chipDialogProgress.setPrefWidth(width);
        chipDialogProgress.setMaxWidth(width);
        boolean started = wish.raised().signum() > 0;
        chipDialogProgress.setVisible(started);
        chipDialogProgress.setManaged(started);
        chipDialogStatus.setText(statusText(wish));

        chipPayRest.setText("Pay the rest: " + formatAmount(remaining));
        boolean fifty = remaining.compareTo(BigDecimal.valueOf(50)) >= 0;
        boolean hundred = remaining.compareTo(BigDecimal.valueOf(100)) >= 0;
        chipPreset50.setVisible(fifty);
        chipPreset50.setManaged(fifty);
        chipPreset100.setVisible(hundred);
        chipPreset100.setManaged(hundred);

        setAmount(remaining.min(BigDecimal.valueOf(100)));
        validateAmount();

        chipDialogLayer.setVisible(true);
        chipDialogLayer.setManaged(true);
        chipAmountField.requestFocus();
        chipAmountField.selectAll();
    }

    private void setAmount(BigDecimal value) {
        chipAmountField.setText(value.stripTrailingZeros().toPlainString());
        chipAmountField.positionCaret(chipAmountField.getText().length());
    }

    private void validateAmount() {
        if (activeWish == null) {
            return;
        }
        BigDecimal amount = parseAmount(chipAmountField.getText());
        boolean tooMuch = amount.compareTo(activeWish.remaining()) > 0;
        boolean valid = amount.signum() > 0 && !tooMuch;

        if (tooMuch) {
            showAmountError("Only " + formatAmount(activeWish.remaining())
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
        if (!chipAmountField.getStyleClass().contains("field-error")) {
            chipAmountField.getStyleClass().add("field-error");
        }
    }

    private void hideAmountError() {
        chipAmountError.setVisible(false);
        chipAmountError.setManaged(false);
        chipAmountField.getStyleClass().remove("field-error");
    }

    private static BigDecimal parseAmount(String text) {
        if (text == null || text.isBlank() || text.equals(".")) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(text.trim());
    }

    private static String formatAmount(BigDecimal amount) {
        return new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.US)).format(amount);
    }
}
