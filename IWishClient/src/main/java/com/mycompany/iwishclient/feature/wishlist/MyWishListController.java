package com.mycompany.iwishclient.feature.wishlist;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.common.ui.ConfirmDialog;
import com.mycompany.iwishclient.feature.catalog.CatalogClientService;
import com.mycompany.iwishclient.feature.catalog.WishCards;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.navigation.SceneManager;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

public class MyWishListController {

    private final WishListService service = new WishListService();
    private final CatalogClientService catalogService = new CatalogClientService();
    private WishListService.WishList currentList;
    private List<WishListService.WishItem> items = List.of();

    @FXML
    private VBox createPane, listPane;
    @FXML
    private TextField titleField;
    @FXML
    private Label title, subtitle, errorLabel, feedbackLabel;
    @FXML
    private Button deleteButton, saveButton;
    @FXML
    private FlowPane cards;
    private Runnable onAddWish;

    public void setOnAddWish(Runnable onAddWish) {
        this.onAddWish = onAddWish;
    }

    private final ChangeListener<Number> onChanged = (obs, old, value) -> {
        boolean renaming = currentList != null && createPane.isVisible();
        if (!renaming) {
            load();
        }
    };

    @FXML
    private void initialize() {
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        titleField.textProperty().addListener((obs, oldV, newV) -> hideError());
        load();
    }

    @FXML
    private void addWish() {
        onAddWish.run();
    }

    @FXML
    private void save() {
        hideFeedback();
        String text = titleField.getText().trim();
        if (text.isEmpty()) {
            showError("Please enter a name for your wish list");
            return;
        }
        String result = service.saveList(text);
        if (!result.startsWith("OK|")) {
            showError("Could not save your wish list Restart the client and try again.");
            return;
        }
        hideError();
        titleField.clear();
        load();
    }

    @FXML
    private void rename() {
        hideFeedback();
        titleField.setText(currentList == null ? "" : currentList.title());
        saveButton.setText("Save name");
        show(createPane, true);
        show(listPane, false);
    }

    @FXML
    private void delete() {
        if (!ConfirmDialog.show(deleteButton.getScene().getWindow(),
                "Delete " + currentList.title() + "?",
                "All wishes will be removed and unfinished gifts will be refunded.", "Delete")) {
            return;
        }
        hideFeedback();
        String result = service.deleteList();
        if ("ERROR".equals(result) || "OFFLINE".equals(result)) {
            showFeedback("Could not delete your wish list. Please try again.", true);
            return;
        }
        titleField.clear();
        hideError();
        load();
    }

    private void load() {
        currentList = service.getList();
        items = service.getItems();
        refresh();
    }

    private void refresh() {
        boolean exists = currentList != null;
        show(createPane, !exists);
        show(listPane, exists);
        deleteButton.setText("Delete list");
        saveButton.setText("Create my wish list");
        if (!exists) {
            return;
        }
        title.setText(currentList.title());
        subtitle.setText(items.isEmpty() ? "No wishes yet. Add your first one."
                : "Wishes: " + items.size() + ". Friends can see this list.");
        cards.getChildren().clear();
        for (WishListService.WishItem item : items) {
            Button remove = new Button("Remove");
            remove.getStyleClass().add("button-secondary");
            remove.setOnAction(e -> {
                if (!ConfirmDialog.show(cards.getScene().getWindow(),
                        "Remove " + item.name() + "?", "It will be removed from your wish list.", "Remove")) {
                    return;
                }
                hideFeedback();
                WishListService.RemoveResult result = service.removeItem(item.wishItemId());
                if (!result.ok()) {
                    String message = (result.message() == null || result.message().isBlank())
                            ? "Could not remove this wish. Please try again."
                            : result.message();
                    showFeedback(message, true);
                    return;
                }
                load();
                String message;
                if (result.refundedCount() > 0) {
                    message = "Wish removed. Refunded " + result.refundedCount() + " contribution"
                            + (result.refundedCount() == 1 ? "" : "s")
                            + " (" + formatRefund(result.refundedAmount()) + " EGP).";
                } else {
                    message = "Wish removed.";
                }
                showFeedback(message, false);
            });
            Node footer = remove;
            if (item.remaining().signum() == 0) {
                Label gift = new Label(giftFrom(item.givers()));
                gift.getStyleClass().add("gift-from");
                gift.setWrapText(true);
                Button watch = new Button("▶ See what's inside");
                watch.getStyleClass().add("button-primary");
                watch.setOnAction(e -> openCelebration(item.wishItemId(), item.name()));
                VBox giftBox = new VBox(8, gift, watch);
                VBox.setMargin(giftBox, new Insets(10, 0, 4, 0));
                footer = giftBox;
            }
            CatalogItemDto dto = catalogService.find(item.itemId());
            if (dto == null) {
                dto = new CatalogItemDto(item.itemId(), item.name(), "", item.category(),
                        item.targetPrice(), null);
            }
            cards.getChildren().add(WishCards.card(dto, footer,
                    catalogService.picture(item.itemId())));
        }
    }

    private void openCelebration(long wishItemId, String itemName) {
        try {
            SceneManager.showCelebrationVideo(wishItemId, itemName);
        } catch (IOException ex) {
            showFeedback("Could not open your surprise. Please try again.", true);
        }
    }

    private void show(VBox pane, boolean visible) {
        pane.setVisible(visible);
        pane.setManaged(visible);
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void hideError() {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    private void showFeedback(String message, boolean error) {
        feedbackLabel.setText(message);
        feedbackLabel.setStyle(error ? "-fx-text-fill: #d32f2f;" : "-fx-text-fill: #2e7d32;");
        feedbackLabel.setVisible(true);
        feedbackLabel.setManaged(true);
    }

    private void hideFeedback() {
        if (feedbackLabel != null) {
            feedbackLabel.setVisible(false);
            feedbackLabel.setManaged(false);
        }
    }

    private static String formatRefund(BigDecimal amount) {
        BigDecimal safe = amount == null ? BigDecimal.ZERO : amount;
        return safe.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private static String giftFrom(List<String> givers) {
        if (givers.isEmpty()) {
            return "A gift from your friends";
        }
        List<String> names = givers.stream().map(n -> n.strip().split("\\s+")[0]).toList();
        int last = names.size() - 1;
        String joined = last == 0 ? names.get(0)
                : String.join(", ", names.subList(0, last)) + " and " + names.get(last);
        return "A gift from " + joined;
    }
}
