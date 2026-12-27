package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

import com.mycompany.iwishclient.App;
import javafx.scene.Node;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public final class WishCards {

    private static final double CARD_WIDTH = 252;
    private static final double PICTURE_HEIGHT = 130;

    public static VBox card(CatalogItemDto item, Node action) {
        return card(item, action, null);
    }

    public static VBox card(CatalogItemDto item, Node action, Image picture) {
        Image resolved = picture;
        if (resolved == null) {
            resolved = bundledPicture(item);
        }
        boolean hasPicture = resolved != null && !resolved.isError();
        if (!hasPicture) {
            resolved = new Image(App.class.getResource("images/bow.png").toExternalForm());
        }
        ImageView pictureView = new ImageView(resolved);
        if (hasPicture) {
            fill(pictureView, resolved);
        } else {
            pictureView.setFitWidth(120);
            pictureView.setFitHeight(70);
            pictureView.setPreserveRatio(true);
        }

        StackPane tile = new StackPane(pictureView);
        tile.setMinHeight(PICTURE_HEIGHT);
        tile.setPrefHeight(PICTURE_HEIGHT);
        tile.setMaxHeight(PICTURE_HEIGHT);
        String category = item.category() == null ? "" : item.category();
        String[] colors = {"surface-wrap-sun", "surface-wrap-sky", "surface-wrap-pink"};
        tile.getStyleClass().addAll(colors[Math.floorMod(category.hashCode(), 3)], "gift-picture");

        Label name = new Label(item.name());
        name.getStyleClass().add("heading-small");
        Label price = new Label(item.price().stripTrailingZeros().toPlainString() + " EGP");
        price.getStyleClass().add("muted");
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);    
        VBox text = new VBox(6, name, price, spacer, action);
        text.setStyle("-fx-padding: 14;");
        VBox.setVgrow(text, Priority.ALWAYS);     
        VBox card = new VBox(tile, text);
        card.setPrefWidth(CARD_WIDTH);
        card.setMaxWidth(CARD_WIDTH);
        card.getStyleClass().add("card");
        card.setStyle("-fx-padding: 0;");
        return card;
    }

    /**
     * Loads the picture bundled with the app for catalog items that have an
     * {@code image} path (for example {@code gifts/headphones.png}). Returns
     * {@code null} when the item has no usable bundled picture.
     */
    public static Image bundledPicture(CatalogItemDto item) {
        if (item == null || item.image() == null || item.image().isBlank()) {
            return null;
        }
        var url = App.class.getResource("images/" + item.image());
        if (url == null) {
            return null;
        }
        Image image = new Image(url.toExternalForm());
        return image.isError() || image.getWidth() <= 0 || image.getHeight() <= 0 ? null : image;
    }

    /**
     * Covers the whole picture area, cropping the edges instead of stretching.
     */
    private static void fill(ImageView view, Image image) {
        fill(view, image, CARD_WIDTH - 2, PICTURE_HEIGHT, 30);
    }

    /**
     * Covers a picture area of the given size with the image, cropping the
     * edges instead of stretching it. {@code arc} is the rounded-corner size
     * (twice the radius).
     */
    public static void fill(ImageView view, Image image, double width, double height, double arc) {
        if (image == null || image.getWidth() <= 0 || image.getHeight() <= 0) {
            return;
        }
        double scale = Math.max(width / image.getWidth(), height / image.getHeight());
        double cropWidth = width / scale;
        double cropHeight = height / scale;
        view.setViewport(new Rectangle2D((image.getWidth() - cropWidth) / 2,
                (image.getHeight() - cropHeight) / 2, cropWidth, cropHeight));
        view.setFitWidth(width);
        view.setFitHeight(height);
        view.setPreserveRatio(false);

        Rectangle clip = new Rectangle(width, height + arc);
        clip.setArcWidth(arc);
        clip.setArcHeight(arc);
        view.setClip(clip);
    }
}
