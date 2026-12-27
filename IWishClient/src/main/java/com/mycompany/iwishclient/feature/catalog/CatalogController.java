package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishclient.feature.wishlist.WishListService;
import com.mycompany.iwishclient.friend.FriendEvents;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.animation.PauseTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.util.Duration;

public class CatalogController {

    @FXML
    private TextField searchField;
    @FXML
    private FlowPane cards;
    @FXML
    private Label messageLabel;

    private final CatalogClientService catalogService = new CatalogClientService();
    private final WishListService wishListService = new WishListService();
    private final Set<Long> addedItemIds = new HashSet<>();
    private Runnable onBack;
    private final PauseTransition searchDelay = new PauseTransition(Duration.millis(300));

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    private final ChangeListener<Number> onChanged = (obs, old, value) -> reload();

    @FXML
    private void initialize() {
        FriendEvents.CATALOG_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        searchDelay.setOnFinished(e -> search());
        searchField.textProperty().addListener((obs, old, value) -> searchDelay.playFromStart());
        reload();
    }

    private void reload() {
        addedItemIds.clear();
        for (WishListService.WishItem item : wishListService.getItems()) {
            if (item.remaining().signum() > 0) {
                addedItemIds.add(item.itemId());
            }
        }
        search();
    }

    @FXML
    private void back() {
        onBack.run();
    }

    @FXML
    private void search() {
        hideMessage();
        String text = searchField.getText() == null ? "" : searchField.getText().trim();
        cards.getChildren().clear();
        List<CatalogClientService.CatalogEntry> entries = catalogService.list(text);
        if (entries.isEmpty()) {
            cards.getChildren().add(new Label("Nothing matches. Try another word."));
            return;
        }
        for (CatalogClientService.CatalogEntry entry : entries) {
            CatalogItemDto item = entry.item();
            Button add = new Button();
            add.getStyleClass().add("button-primary");
            boolean added = addedItemIds.contains(item.itemId());
            add.setText(added ? "On your list" : "Add to my list");
            add.setDisable(added);
            add.setOnAction(e -> {
                String result = wishListService.addItem(item.itemId());
                if (result.startsWith("OK|")) {
                    addedItemIds.add(item.itemId());
                    search();
                } else if ("NO_LIST".equals(result)) {
                    showMessage("Create your wish list first before adding gifts.");
                } else {
                    showMessage("Could not add this gift (" + result + ").");
                }
            });
            cards.getChildren().add(WishCards.card(item, add,
                    entry.hasPicture() ? catalogService.picture(item.itemId()) : null));
        }
    }

    private void showMessage(String text) {
        messageLabel.setText(text);
        messageLabel.setVisible(true);
        messageLabel.setManaged(true);
    }

    private void hideMessage() {
        messageLabel.setVisible(false);
        messageLabel.setManaged(false);
    }
}
