package com.mycompany.iwishclient.feature.wishlist;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import com.mycompany.iwishclient.feature.catalog.CatalogItem;
import com.mycompany.iwishclient.feature.catalog.Store;
import com.mycompany.iwishclient.feature.catalog.WishCards;

public class MyWishListController {
    @FXML private VBox createPane, listPane;
    @FXML private TextField titleField;
    @FXML private Label title, subtitle;
    @FXML private Button deleteButton, saveButton;
    @FXML private FlowPane cards;
    private Runnable onAddWish;

    public void setOnAddWish(Runnable onAddWish) { this.onAddWish = onAddWish; }

    @FXML private void initialize() { refresh(); }

    @FXML private void addWish() { onAddWish.run(); }

    @FXML private void save() {
        String text = titleField.getText().trim();
        if (text.isEmpty()) return;
        Store.listTitle = text; // TODO: WISHLIST_SAVE
        refresh();
    }

    @FXML private void rename() {
        titleField.setText(Store.listTitle);
        saveButton.setText("Save name");
        show(createPane, true);
        show(listPane, false);
    }

    @FXML private void delete() {
        if (!deleteButton.getText().startsWith("Confirm")) {
            deleteButton.setText("Confirm delete");
            return;
        }
        Store.listTitle = null; // TODO: WISHLIST_DELETE
        Store.MINE.clear();
        titleField.clear();
        refresh();
    }

    private void refresh() {
        boolean exists = Store.listTitle != null;
        show(createPane, !exists);
        show(listPane, exists);
        deleteButton.setText("Delete list");
        saveButton.setText("Create my wish list");
        if (!exists) return;
        title.setText(Store.listTitle);
        subtitle.setText(Store.MINE.isEmpty() ? "No wishes yet. Add your first one."
                : "Wishes: " + Store.MINE.size() + ". Friends can see this list.");
        cards.getChildren().clear();
        for (CatalogItem item : Store.MINE) {
            Button remove = new Button("Remove");
            remove.getStyleClass().add("button-secondary");
            remove.setOnAction(e -> {
                Store.MINE.remove(item); // TODO: WISH_ITEM_REMOVE
                refresh();
            });
            cards.getChildren().add(WishCards.card(item, remove));
        }
    }

    private void show(VBox pane, boolean visible) {
        pane.setVisible(visible);
        pane.setManaged(visible);
    }
}
