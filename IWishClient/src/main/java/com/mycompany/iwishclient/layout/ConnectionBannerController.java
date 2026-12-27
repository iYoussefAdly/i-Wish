package com.mycompany.iwishclient.layout;

import com.mycompany.iwishclient.friend.FriendEvents;
import javafx.animation.PauseTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/** Covers the whole window while the server cannot be reached. */
public class ConnectionBannerController {

    @FXML
    private StackPane banner;
    @FXML
    private Button retryButton;
    @FXML
    private Label status;

    // Keeps "Connecting..." on screen long enough to be seen, even when the attempt fails at once.
    private final PauseTransition showResult = new PauseTransition(Duration.seconds(1));
    private final ChangeListener<Number> onFailedAttempt = (obs, old, value) -> showResult.playFromStart();

    @FXML
    private void initialize() {
        showResult.setOnFinished(e -> {
            ready();
            status.setText("Still can't reach the server. We keep trying.");
        });
        FriendEvents.ATTEMPTS.addListener(new WeakChangeListener<>(onFailedAttempt));
        hide();
    }

    public void show() {
        showResult.stop();
        ready();
        status.setText("We also keep trying automatically.");
        banner.setVisible(true);
        retryButton.requestFocus();
    }

    public void hide() {
        showResult.stop();
        banner.setVisible(false);
    }

    private void ready() {
        retryButton.setDisable(false);
        retryButton.setText("Try again");
    }

    @FXML
    private void retry() {
        retryButton.setDisable(true);
        retryButton.setText("Connecting...");
        FriendEvents.retryNow();
    }
}
