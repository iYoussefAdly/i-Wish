package com.mycompany.iwishclient.feature.wishlist;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishclient.feature.catalog.CatalogClientService;
import com.mycompany.iwishclient.feature.catalog.WishCards;
import java.util.List;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class MyWishListController {

    private final WishListService service = new WishListService();
    private final CatalogClientService catalogService = new CatalogClientService();
    private WishListService.WishList currentList;
    private List<WishListService.WishItem> items = List.of();

    @FXML private VBox createPane, listPane;
    @FXML private TextField titleField;
    @FXML private Label title, subtitle, errorLabel;
    @FXML private Button deleteButton, saveButton;
    @FXML private FlowPane cards;
    private Runnable onAddWish;

    public void setOnAddWish(Runnable onAddWish) {
        this.onAddWish = onAddWish;
    }

    @FXML private void initialize() {
        titleField.textProperty().addListener((obs, oldV, newV) -> hideError());
        load();
    }

    @FXML private void addWish() { onAddWish.run(); }

        @FXML private void save() {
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

    @FXML private void rename() {
        titleField.setText(currentList == null ? "" : currentList.title());
        saveButton.setText("Save name");
        show(createPane, true);
        show(listPane, false);
    }

    @FXML private void delete() {
        if (!confirmDelete()) {
            return;
        }
        String result = service.deleteList();
                if ("ERROR".equals(result) || "OFFLINE".equals(result)) {
            showError("Could not delete your wish list. Please try again.");
        }
        titleField.clear();
        hideError();    
        load();
    }

    private boolean confirmDelete() {
        Stage dialog = new Stage(StageStyle.TRANSPARENT);
        dialog.initOwner(deleteButton.getScene().getWindow());
        dialog.initModality(Modality.WINDOW_MODAL);

        Label heading = new Label("Delete your wish list?");
        heading.getStyleClass().add("chip-dialog-title");
        Label message = new Label("Your friends will not see this list any more.");
        message.getStyleClass().add("muted-body");
        message.setWrapText(true);

        boolean[] confirmed = {false};
        Button cancel = new Button("Cancel");
        cancel.getStyleClass().add("button-secondary");
        cancel.setCancelButton(true);
        cancel.setOnAction(e -> dialog.close());
        Button confirm = new Button("Delete");
        confirm.getStyleClass().add("button-accent");
        confirm.setOnAction(e -> {
            confirmed[0] = true;
            dialog.close();
        });

        HBox buttons = new HBox(10, cancel, confirm);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        VBox box = new VBox(14, heading, message, buttons);
        box.getStyleClass().addAll("dialog", "chip-dialog");
        box.setPrefWidth(360);

        StackPane root = new StackPane(box);
        root.setStyle("-fx-background-color: transparent; -fx-padding: 32;");
        Scene scene = new Scene(root, Color.TRANSPARENT);
        scene.getStylesheets().addAll(deleteButton.getScene().getStylesheets());
        dialog.setScene(scene);
        dialog.showAndWait();
        return confirmed[0];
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
                if ("OK".equals(service.removeItem(item.wishItemId()))) {
                    load();
                }
            });
            CatalogItemDto dto = catalogService.find(item.itemId());
            if (dto == null) {
                dto = new CatalogItemDto(item.itemId(), item.name(), "", item.category(),
                        item.targetPrice(), null);
            }
            cards.getChildren().add(WishCards.card(dto, remove,
                    catalogService.picture(item.itemId())));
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