package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import com.mycompany.iwishclient.App;

public final class WishCards {

    public static VBox card(CatalogItemDto item, Button action) {
        return card(item, action, null);
    }

    public static VBox card(CatalogItemDto item, Button action, Image picture) {
        Image resolved = picture;
        if (resolved == null && item.image() != null && !item.image().isBlank()) {
            var url = App.class.getResource("images/" + item.image());
            if (url != null) {
                resolved = new Image(url.toExternalForm(), true);
            }
        }
        if (resolved == null) {
            resolved = new Image(App.class.getResource("images/bow.png").toExternalForm(), true);
        }
        ImageView pictureView = new ImageView(resolved);
        pictureView.setFitWidth(120);
        pictureView.setFitHeight(70);
        pictureView.setPreserveRatio(true);

        StackPane tile = new StackPane(pictureView);
        tile.setMinHeight(110);
        String category = item.category() == null ? "" : item.category();
        String[] colors = {"surface-wrap-sun", "surface-wrap-sky", "surface-wrap-pink"};
        tile.getStyleClass().addAll(colors[Math.floorMod(category.hashCode(), 3)], "gift-picture");

        Label name = new Label(item.name());
        name.getStyleClass().add("heading-small");
        Label price = new Label(item.price().stripTrailingZeros().toPlainString() + " EGP");
        price.getStyleClass().add("muted");
        VBox text = new VBox(6, name, price, action);
        text.setStyle("-fx-padding: 14;");
        VBox card = new VBox(tile, text);
        card.setPrefWidth(296);
        card.getStyleClass().add("card");
        card.setStyle("-fx-padding: 0;");
        return card;
    }
}