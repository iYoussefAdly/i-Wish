package com.mycompany.iwishclient.celebration;

import java.io.IOException;
import java.util.Locale;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import com.mycompany.iwishclient.navigation.SceneManager;

/**
 * Celebration video ("Gift received") full-screen view.
 */
public class CelebrationVideoController {

    private static final double DESIGN_WIDTH = 1280.0;
    private static final double DESIGN_HEIGHT = 800.0;
    private static final double VIDEO_WIDTH = 640.0;
    private static final double VIDEO_HEIGHT = 360.0;
    private static final double VIDEO_ARC = 40.0;

    private static final ConfettiSpec[] CONFETTI_SPECS = {
        new ConfettiSpec(0.07, 712.03, 17.894, 19.077, 10.314, 16.106, -36.7, "confetti-ribbon"),
        new ConfettiSpec(67.9, 524.56, 25.252, 24.067, 11.743, 23.224, -49.19, "confetti-sun"),
        new ConfettiSpec(154.77, 394.17, 22.323, 25.236, 15.385, 20.885, -23.0, "confetti-primary"),
        new ConfettiSpec(1134.4, 290.35, 19.633, 24.785, 10.683, 22.372, 26.84, "confetti-lilac"),
        new ConfettiSpec(192.24, 221.42, 19.838, 16.543, 11.428, 16.949, -69.96, "confetti-pink"),
        new ConfettiSpec(1106.09, 45.48, 10.667, 19.851, 10.188, 19.606, -1.41, "confetti-sun"),
        new ConfettiSpec(1145.3, 37.97, 17.522, 20.476, 10.924, 17.441, -26.31, "confetti-sky"),
        new ConfettiSpec(1154.42, 401.59, 17.933, 20.156, 9.324, 18.056, 34.62, "confetti-lilac"),
        new ConfettiSpec(1142.18, 351.65, 21.325, 24.397, 14.904, 20.351, -21.5, "confetti-primary"),
        new ConfettiSpec(1101.92, 86.64, 17.866, 18.025, 14.553, 14.777, 14.91, "confetti-sky"),
        new ConfettiSpec(193.5, 54.98, 20.744, 20.875, 15.97, 16.2, -21.18, "confetti-lilac"),
        new ConfettiSpec(181.76, 344.77, 19.084, 17.658, 12.743, 15.378, -67.5, "confetti-pink"),
        new ConfettiSpec(1114.55, 684.6, 26.623, 27.258, 15.082, 23.078, -41.78, "confetti-ribbon"),
        new ConfettiSpec(332.51, 8.18, 16.302, 12.454, 9.986, 14.76, 79.75, "confetti-sun"),
        new ConfettiSpec(1091.35, 183.43, 25.397, 20.721, 10.992, 22.943, 61.06, "confetti-pink"),
        new ConfettiSpec(616.47, -11.83, 24.671, 21.925, 15.304, 20.369, -67.54, "confetti-ribbon"),
        new ConfettiSpec(26.46, 700.32, 13.642, 25.018, 9.505, 23.687, -10.44, "confetti-sun"),
        new ConfettiSpec(280.7, 154.42, 19.062, 19.156, 12.515, 14.523, -43.11, "confetti-sky"),
        new ConfettiSpec(607.82, 25.53, 24.459, 19.537, 8.882, 23.19, 59.08, "confetti-pink"),
        new ConfettiSpec(46.7, 674.63, 27.275, 21.337, 14.891, 23.927, -72.69, "confetti-sun"),
        new ConfettiSpec(1111.59, 301.96, 20.574, 17.211, 9.878, 18.049, -61.92, "confetti-lilac"),
        new ConfettiSpec(392.76, 754.92, 25.606, 24.053, 15.953, 20.324, -59.55, "confetti-sky"),
        new ConfettiSpec(1156.97, 155.64, 13.271, 15.447, 13.162, 15.354, 0.41, "confetti-lilac"),
        new ConfettiSpec(1176.83, 376.02, 20.489, 18.631, 9.497, 18.467, 53.42, "confetti-ribbon"),
        new ConfettiSpec(931.78, 20.29, 21.341, 20.771, 10.391, 19.417, 47.56, "confetti-lilac"),
        new ConfettiSpec(540.76, 45.74, 26.043, 21.878, 14.183, 22.229, -66.47, "confetti-sun"),
        new ConfettiSpec(1146.62, 520.64, 21.182, 21.074, 15.671, 14.252, -41.92, "confetti-primary"),
        new ConfettiSpec(1118.58, 28.87, 17.322, 14.867, 9.088, 14.803, 62.68, "confetti-lilac"),
        new ConfettiSpec(89.13, 7.41, 26.155, 25.035, 12.84, 23.457, 49.28, "confetti-pink"),
        new ConfettiSpec(166.4, 157.73, 15.298, 17.94, 13.399, 16.433, 6.98, "confetti-ribbon"),
        new ConfettiSpec(1246.21, 329.63, 19.014, 24.651, 13.39, 21.743, 16.5, "confetti-sun"),
        new ConfettiSpec(524.71, 38.17, 23.809, 14.923, 9.841, 22.076, -75.9, "confetti-primary"),
        new ConfettiSpec(181.05, 721.92, 19.346, 19.239, 12.07, 15.222, 46.38, "confetti-sky"),
        new ConfettiSpec(97.32, 212.72, 14.211, 20.245, 13.172, 19.561, 3.1, "confetti-pink"),
        new ConfettiSpec(1235.36, 58.68, 18.941, 14.285, 11.307, 17.145, 79.33, "confetti-ribbon"),
        new ConfettiSpec(7.75, 314.42, 18.428, 14.248, 8.731, 16.342, -67.85, "confetti-sun"),
        new ConfettiSpec(979.6, 584.82, 24.845, 17.268, 11.495, 22.549, -73.99, "confetti-primary"),
        new ConfettiSpec(1004.72, 516.24, 16.644, 20.124, 12.577, 17.48, 14.88, "confetti-sky"),
        new ConfettiSpec(1064.93, 759.82, 21.395, 16.479, 11.504, 18.871, -73.15, "confetti-primary"),
        new ConfettiSpec(1228.61, 271.49, 19.432, 15.957, 8.634, 17.428, -61.22, "confetti-sky"),
        new ConfettiSpec(1203.53, 606.72, 18.619, 18.162, 9.657, 16.382, -47.76, "confetti-pink"),
        new ConfettiSpec(131.19, 706.12, 23.294, 24.924, 14.401, 20.352, -33.83, "confetti-ribbon"),
        new ConfettiSpec(1098.78, 431.98, 21.318, 21.951, 14.99, 16.706, -29.86, "confetti-primary"),
        new ConfettiSpec(236.27, 451.75, 24.127, 22.014, 9.852, 22.988, -51.53, "confetti-lilac")
    };

    @FXML
    private StackPane rootPane;

    @FXML
    private Label celebrationTitle;

    @FXML
    private AnchorPane confettiLayer;

    @FXML
    private AnchorPane videoContainer;

    @FXML
    private void initialize() {
        Rectangle rootClip = new Rectangle();
        rootClip.widthProperty().bind(rootPane.widthProperty());
        rootClip.heightProperty().bind(rootPane.heightProperty());
        rootPane.setClip(rootClip);

        Rectangle videoClip = new Rectangle(VIDEO_WIDTH, VIDEO_HEIGHT);
        videoClip.setArcWidth(VIDEO_ARC);
        videoClip.setArcHeight(VIDEO_ARC);
        videoContainer.setClip(videoClip);

        populateConfetti();
    }

    /** Sets the wish name shown in "Your <wish> is on its way!". */
    public void setWishTitle(String wishTitle) {
        if (wishTitle == null || wishTitle.isBlank()) {
            return;
        }
        celebrationTitle.setText("Your " + wishTitle.toLowerCase(Locale.US) + " is on its way!");
    }

    @FXML
    private void backToWishList() {
        try {
            SceneManager.showMain();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    private void populateConfetti() {
        for (ConfettiSpec spec : CONFETTI_SPECS) {
            Region piece = new Region();
            piece.setMinSize(spec.width, spec.height);
            piece.setPrefSize(spec.width, spec.height);
            piece.setMaxSize(spec.width, spec.height);
            piece.setRotate(spec.rotate);
            piece.getStyleClass().addAll("celebration-confetti", spec.colorClass);

            double centerX = spec.boxX + spec.boxWidth / 2.0;
            double centerY = spec.boxY + spec.boxHeight / 2.0;

            if (centerX < DESIGN_WIDTH / 2.0) {
                AnchorPane.setLeftAnchor(piece, centerX - spec.width / 2.0);
            } else {
                AnchorPane.setRightAnchor(piece, DESIGN_WIDTH - (centerX + spec.width / 2.0));
            }

            if (centerY < DESIGN_HEIGHT / 2.0) {
                AnchorPane.setTopAnchor(piece, centerY - spec.height / 2.0);
            } else {
                AnchorPane.setBottomAnchor(piece, DESIGN_HEIGHT - (centerY + spec.height / 2.0));
            }

            confettiLayer.getChildren().add(piece);
        }
    }

    private static final class ConfettiSpec {
        final double boxX;
        final double boxY;
        final double boxWidth;
        final double boxHeight;
        final double width;
        final double height;
        final double rotate;
        final String colorClass;

        ConfettiSpec(double boxX, double boxY, double boxWidth, double boxHeight,
                double width, double height, double rotate, String colorClass) {
            this.boxX = boxX;
            this.boxY = boxY;
            this.boxWidth = boxWidth;
            this.boxHeight = boxHeight;
            this.width = width;
            this.height = height;
            this.rotate = rotate;
            this.colorClass = colorClass;
        }
    }
}
