package com.mycompany.iwishclient.gift;

import java.io.IOException;
import java.util.Locale;
import java.util.Random;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import com.mycompany.iwishclient.navigation.SceneManager;

/**
 * Full screen celebration shown when a friend's wish is fully funded.
 */
public class GiftReceivedController {

    private static final Color[] CONFETTI_COLORS = {
        Color.web("#d43a33"),
        Color.web("#0e6b57"),
        Color.web("#ffc53d"),
        Color.web("#c4e2f5"),
        Color.web("#f8cfd8"),
        Color.web("#e3d5f8"),
        Color.web("#16312c")
    };

    @FXML
    private StackPane page;

    @FXML
    private Canvas confettiCanvas;

    @FXML
    private Label giftTitle;

    @FXML
    private StackPane videoLayer;

    @FXML
    private Label videoMessage;

    /** Sets the wish name shown in "Your <wish> is on its way!". */
    public void setWishTitle(String wishTitle) {
        if (wishTitle == null || wishTitle.isBlank()) {
            return;
        }
        giftTitle.setText("Your " + wishTitle.toLowerCase(Locale.US) + " is on its way!");
    }

    @FXML
    private void initialize() {
        confettiCanvas.widthProperty().bind(page.widthProperty());
        confettiCanvas.heightProperty().bind(page.heightProperty());
        confettiCanvas.widthProperty().addListener((obs, oldValue, newValue) -> drawConfetti());
        confettiCanvas.heightProperty().addListener((obs, oldValue, newValue) -> drawConfetti());
        drawConfetti();
    }

    @FXML
    private void playCelebration() {
        // TODO(video): play videos/celebration.mp4 in a MediaView once the team provides it.
        videoMessage.setText("The celebration video is coming soon 🎉");
        videoLayer.setVisible(true);
        videoLayer.setManaged(true);
    }

    @FXML
    private void closeVideo() {
        videoLayer.setVisible(false);
        videoLayer.setManaged(false);
    }

    @FXML
    private void backToMyWishList() {
        try {
            SceneManager.showMain();
        } catch (IOException ex) {
            throw new IllegalStateException("Could not open the main screen", ex);
        }
    }

    private void drawConfetti() {
        GraphicsContext gc = confettiCanvas.getGraphicsContext2D();
        double width = confettiCanvas.getWidth();
        double height = confettiCanvas.getHeight();
        gc.clearRect(0, 0, width, height);
        if (width <= 0 || height <= 0) {
            return;
        }

        Random random = new Random(7);
        for (int i = 0; i < 110; i++) {
            double x = random.nextDouble() * width;
            double y = random.nextDouble() * height;
            double size = 6 + random.nextDouble() * 7;
            Color color = CONFETTI_COLORS[random.nextInt(CONFETTI_COLORS.length)];

            gc.save();
            gc.translate(x, y);
            gc.rotate(random.nextDouble() * 360);
            gc.setFill(color);
            if (random.nextBoolean()) {
                gc.fillRoundRect(-size / 2, -size / 4, size, size / 2, 2, 2);
            } else {
                gc.fillOval(-size / 3, -size / 3, size * 0.66, size * 0.66);
            }
            gc.restore();
        }
    }
}
