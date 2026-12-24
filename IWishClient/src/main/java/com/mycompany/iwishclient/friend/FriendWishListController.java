package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.contribution.ContributionResponse;
import com.mycompany.iwishclient.contribution.ContributionService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class FriendWishListController {

    private static final double CARD_BAR_WIDTH = 252.0;

    private static final double DIALOG_BAR_WIDTH = 430.0;

    private static final String FRIEND_NAME = "Sara";

    @FXML
    private HBox fillDeskLamp;
    @FXML
    private HBox fillCamera;
    @FXML
    private HBox fillBoardGame;
    @FXML
    private HBox fillBackpack;

    @FXML
    private Label statusDeskLamp;
    @FXML
    private Label statusCamera;
    @FXML
    private Label statusBoardGame;
    @FXML
    private Label statusBackpack;

    @FXML
    private Button chipButtonDeskLamp;
    @FXML
    private Button chipButtonCamera;
    @FXML
    private Button chipButtonBoardGame;
    @FXML
    private Button chipButtonBackpack;

    @FXML
    private Region bowDeskLamp;
    @FXML
    private Region bowCamera;
    @FXML
    private Region bowBoardGame;
    @FXML
    private Region bowBackpack;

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
    private final ContributionService contributionService = new ContributionService();
    private final List<Wish> wishes = new ArrayList<>();
    private Wish activeWish;

    private Consumer<String> onWishCompleted;

    public void setOnWishCompleted(Consumer<String> onWishCompleted) {
        this.onWishCompleted = onWishCompleted;
    }

    private static final class Wish {

        final long wishItemId;
        final String title;
        final String dialogName;
        final String icon;
        int price;
        int paid;
        final HBox fillBox;
        final Label status;
        final Region bow;
        final Button chipButton;

        Wish(long wishItemId, String title, String dialogName, String icon, int price, int paid,
                HBox fillBox, Label status, Region bow, Button chipButton) {
            this.wishItemId = wishItemId;
            this.title = title;
            this.dialogName = dialogName;
            this.icon = icon;
            this.price = price;
            this.paid = paid;
            this.fillBox = fillBox;
            this.status = status;
            this.bow = bow;
            this.chipButton = chipButton;
        }

        int remaining() {
            return price - paid;
        }

        boolean isComplete() {
            return paid >= price;
        }
    }

    @FXML
    private void initialize() {
        wishes.add(new Wish(1L, "Desk lamp", "desk lamp", "💡", 600, 400,
                fillDeskLamp, statusDeskLamp, bowDeskLamp, chipButtonDeskLamp));
        wishes.add(new Wish(2L, "Instant camera", "instant camera", "📷", 4800, 1200,
                fillCamera, statusCamera, bowCamera, chipButtonCamera));
        wishes.add(new Wish(3L, "Board game", "board game", "🎲", 780, 0,
                fillBoardGame, statusBoardGame, bowBoardGame, chipButtonBoardGame));
        wishes.add(new Wish(4L, "Leather backpack", "leather backpack", "🎒", 1850, 1850,
                fillBackpack, statusBackpack, bowBackpack, chipButtonBackpack));

        for (Wish wish : wishes) {
            updateWishCard(wish);
        }

        chipAmountField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null && !newValue.matches("\\d*")) {
                chipAmountField.setText(oldValue == null ? "" : oldValue);
                return;
            }
            validateAmount();
        });

    }

    @FXML
    private void openDeskLampChipIn() {
        openChipIn(wishes.get(0));
    }

    @FXML
    private void openCameraChipIn() {
        openChipIn(wishes.get(1));
    }

    @FXML
    private void openBoardGameChipIn() {
        openChipIn(wishes.get(2));
    }

    @FXML
    private void setAmount50() {
        setAmount(50);
    }

    @FXML
    private void setAmount100() {
        setAmount(100);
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
        long amount = parseAmount(chipAmountField.getText());
        int remaining = activeWish.remaining();
        if (amount <= 0 || amount > remaining) {
            return;
        }

        Wish wish = activeWish;
        ContributionResponse response = contributionService.contribute(wish.wishItemId, String.valueOf(amount));

        if (!response.ok()) {
            validateAmount();
            String message = (response.message() == null || response.message().isBlank())
                    ? "Could not send your contribution. Please try again."
                    : response.message();
            showAmountError(message);
            return;
        }

        wish.paid = response.raised().intValue();
        wish.price = response.raised().add(response.remaining()).intValue();
        updateWishCard(wish);

        boolean completed = response.completed();
        String title = wish.title;
        closeChipDialog();

        if (completed && onWishCompleted != null) {
            onWishCompleted.accept(title);
        }
    }

    private void openChipIn(Wish wish) {
        activeWish = wish;
        int remaining = wish.remaining();

        chipDialogIcon.setText(wish.icon);
        chipDialogTitle.setText("Chip in for the " + wish.dialogName);
        chipDialogSubtitle.setText("For " + FRIEND_NAME + ", " + formatAmount(wish.price) + " EGP");

        updateDialogProgress();

        chipPayRest.setText("Pay the rest: " + formatAmount(remaining));
        chipPayRest.setVisible(remaining > 0);
        chipPayRest.setManaged(remaining > 0);
        chipPreset50.setVisible(remaining >= 50);
        chipPreset50.setManaged(remaining >= 50);
        chipPreset100.setVisible(remaining >= 100);
        chipPreset100.setManaged(remaining >= 100);

        chipAmountField.setText(String.valueOf(Math.min(100, remaining)));
        validateAmount();

        chipDialogLayer.setVisible(true);
        chipDialogLayer.setManaged(true);
        chipAmountField.requestFocus();
        chipAmountField.selectAll();
    }

    private void setAmount(int value) {
        chipAmountField.setText(String.valueOf(value));
        chipAmountField.positionCaret(chipAmountField.getText().length());
    }

    private void validateAmount() {
        if (activeWish == null) {
            return;
        }
        int remaining = activeWish.remaining();
        String text = chipAmountField.getText() == null ? "" : chipAmountField.getText().trim();
        long amount = parseAmount(text);
        boolean tooMuch = amount > remaining;
        boolean valid = !text.isEmpty() && amount > 0 && !tooMuch;

        if (tooMuch) {
            showAmountError("Only " + formatAmount(remaining)
                    + " EGP is left. Lower the amount to pay the rest.");
        } else {
            hideAmountError();
        }

        chipConfirmButton.setDisable(!valid);
        chipConfirmButton.setText(valid ? "Chip in " + formatAmount((int) amount) + " EGP" : "Chip in");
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

    private void updateDialogProgress() {
        if (activeWish == null) {
            return;
        }
        Wish wish = activeWish;
        double ratio = wish.price == 0 ? 0 : (double) wish.paid / wish.price;
        double width = DIALOG_BAR_WIDTH * ratio;
        chipDialogProgress.setPrefWidth(width);
        chipDialogProgress.setMaxWidth(width);
        boolean started = wish.paid > 0;
        chipDialogProgress.setVisible(started);
        chipDialogProgress.setManaged(started);

        if (wish.isComplete()) {
            chipDialogStatus.setText("Paid in full");
        } else if (wish.paid == 0) {
            chipDialogStatus.setText("Be the first to chip in");
        } else {
            chipDialogStatus.setText(formatAmount(wish.paid) + " paid, "
                    + formatAmount(wish.remaining()) + " to go");
        }
    }

    private void updateWishCard(Wish wish) {
        double ratio = wish.price == 0 ? 0 : (double) wish.paid / wish.price;
        double width = CARD_BAR_WIDTH * ratio;
        wish.fillBox.setPrefWidth(width);
        wish.fillBox.setMaxWidth(width);
        boolean started = wish.paid > 0;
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
        } else if (wish.paid == 0) {
            wish.status.setText("Be the first to chip in");
            wish.status.getStyleClass().remove("wish-card-status-done");
            wish.bow.getStyleClass().remove("ribbon-bow-done");
            wish.chipButton.setText("Chip in");
            wish.chipButton.setDisable(false);
        } else {
            wish.status.setText(formatAmount(wish.paid) + " paid, "
                    + formatAmount(wish.remaining()) + " to go");
            wish.status.getStyleClass().remove("wish-card-status-done");
            wish.bow.getStyleClass().remove("ribbon-bow-done");
            wish.chipButton.setText("Chip in");
            wish.chipButton.setDisable(false);
        }
    }

    private static void addStyleClass(javafx.scene.Node node, String styleClass) {
        if (!node.getStyleClass().contains(styleClass)) {
            node.getStyleClass().add(styleClass);
        }
    }

    private static long parseAmount(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        try {
            return Long.parseLong(text.trim());
        } catch (NumberFormatException ex) {
            return Long.MAX_VALUE;
        }
    }

    private static String formatAmount(int amount) {
        return String.format(Locale.US, "%,d", amount);
    }
}
