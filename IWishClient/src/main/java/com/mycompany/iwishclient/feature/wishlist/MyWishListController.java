package com.mycompany.iwishclient.feature.wishlist;

import com.mycompany.common.model.CatalogItemDto;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import com.mycompany.iwishclient.feature.catalog.WishCards;
import java.util.ArrayList;
import java.util.List;

public class MyWishListController {

    public static String listTitle;  // Name of wish List
    public static final List<CatalogItemDto> MINE = new ArrayList<>();// gift which user add to his list 

    @FXML
    private VBox createPane, listPane;
    @FXML
    private TextField titleField;
    @FXML
    private Label title, subtitle, errorLabel;
    @FXML
    private Button deleteButton, saveButton;
    @FXML
    private FlowPane cards;
    private Runnable onAddWish;

    public void setOnAddWish(Runnable onAddWish) {
        this.onAddWish = onAddWish;
    }

    @FXML
    private void initialize() {
        titleField.textProperty().addListener((obs, oldV, newV) -> hideError());
        refresh();
    }

    @FXML
    private void addWish() {
        onAddWish.run();
    }

    @FXML
    private void save() {
        String text = titleField.getText().trim();
        if (text.isEmpty()) {
            showError("Please enter a name for your wish list");
            return;
        }

        hideError();
        listTitle = text; // TODO: WISHLIST_SAVE
        refresh();
    }

    @FXML
    private void rename() {
        titleField.setText(listTitle);
        saveButton.setText("Save name");
        show(createPane, true);
        show(listPane, false);
    }

    @FXML
    private void delete() {
        if (!deleteButton.getText().startsWith("Confirm")) {
            deleteButton.setText("Confirm delete");
            return;
        }
        listTitle = null; // TODO: WISHLIST_DELETE
        MINE.clear();
        titleField.clear();
        refresh();
    }

    private void refresh() {
        boolean exists = listTitle != null;
        show(createPane, !exists);
        show(listPane, exists);
        deleteButton.setText("Delete list");
        saveButton.setText("Create my wish list");
        if (!exists) {
            return;
        }
        title.setText(listTitle);
        subtitle.setText(MINE.isEmpty() ? "No wishes yet. Add your first one."
                : "Wishes: " + MINE.size() + ". Friends can see this list.");
        cards.getChildren().clear();
        for (CatalogItemDto item : MINE) {
            Button remove = new Button("Remove");
            remove.getStyleClass().add("button-secondary");
            remove.setOnAction(e -> {
                MINE.remove(item); // TODO: WISH_ITEM_REMOVE
                refresh();
            });
            cards.getChildren().add(WishCards.card(item, remove));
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
}
