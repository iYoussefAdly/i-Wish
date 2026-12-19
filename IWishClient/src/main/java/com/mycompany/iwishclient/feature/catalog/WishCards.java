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

    public static VBox card(CatalogItemDto  item, Button action) {
        String url = item.image() != null && !item.image().isBlank()
                ? App.class.getResource("images/" + item.image()).toExternalForm()
                : App.class.getResource("images/bow.png").toExternalForm();
        ImageView picture = new ImageView(new Image(url, true));
        picture.setFitWidth(120);
        picture.setFitHeight(70);
        picture.setPreserveRatio(true);

        StackPane tile = new StackPane(picture);
        tile.setMinHeight(110);
        String[] colors = {"surface-wrap-sun", "surface-wrap-sky", "surface-wrap-pink"};
        tile.getStyleClass().addAll(colors[Math.floorMod(item.category().hashCode(), 3)], "gift-picture");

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
