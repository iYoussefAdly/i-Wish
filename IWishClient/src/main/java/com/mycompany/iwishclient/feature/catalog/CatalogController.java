package com.mycompany.iwishclient.feature.catalog;
import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.common.model.CatalogStore;
import com.mycompany.iwishclient.feature.wishlist.MyWishListController;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;

public class CatalogController {
    @FXML private TextField searchField;
    @FXML private FlowPane cards;
    private Runnable onBack;

    public void setOnBack(Runnable onBack) { this.onBack = onBack; }

    @FXML private void initialize() { search(); }

    @FXML private void back() { onBack.run(); }

    @FXML private void search() {
        String text = searchField.getText().trim().toLowerCase();
        cards.getChildren().clear();
        for (CatalogItemDto item : CatalogStore.giftItems) {
            if (!(item.name() + " " + item.category()).toLowerCase().contains(text)) continue;
            Button add = new Button();
            add.getStyleClass().add("button-primary");
            boolean added = MyWishListController.MINE.contains(item);
            add.setText(added ? "On your list" : "Add to my list");
            add.setDisable(added);
            add.setOnAction(e -> {
                MyWishListController.MINE.add(item); // TODO: WISH_ITEM_ADD
                search();
            });
            cards.getChildren().add(WishCards.card(item, add));
        }
        if (cards.getChildren().isEmpty()) cards.getChildren().add(new Label("Nothing matches. Try another word."));
    }
}
