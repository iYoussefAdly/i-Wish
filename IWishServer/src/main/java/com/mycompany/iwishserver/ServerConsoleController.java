package com.mycompany.iwishserver;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;

 public class ServerConsoleController {

    private static final int PORT = TcpServer.PORT;
    private static final DateTimeFormatter SECONDS = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter MINUTES = DateTimeFormatter.ofPattern("HH:mm");

    @FXML private HBox statusPill;
    @FXML private StackPane statusIcon;
    @FXML private Label statusText;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    @FXML private HBox problemBanner;
    @FXML private StackPane problemIcon;
    @FXML private Label problemText;

    @FXML private VBox clientsBox;
    @FXML private Label noClients;
    @FXML private ScrollPane activityScroll;
    @FXML private VBox activityBox;

    @FXML private TextField nameField;
    @FXML private TextField descriptionField;
    @FXML private TextField categoryField;
    @FXML private TextField priceField;
    @FXML private StackPane picturePicker;
    @FXML private Button addButton;

    private boolean running = false;
    private TcpServer tcpServer;

    @FXML
    private void initialize() {
        problemIcon.getChildren().setAll(Icons.of("alert", 20, "#16312c"));
        picturePicker.getChildren().setAll(Icons.of("image", 36, "#0e6b57"));

        // the Add button depends on these fields, so it is checked again whenever one changes
        nameField.textProperty().addListener((o, a, b) -> refresh());
        categoryField.textProperty().addListener((o, a, b) -> refresh());
        priceField.textProperty().addListener((o, a, b) -> refresh());
        refresh();
    }

    /** Called when the window closes. Stops the TCP server and closes the port. */
    public void shutdown() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
        running = false;
    }

    // ---- buttons --------------------------------------------------------

    @FXML
    private void onStart() {
        if (running) {
            return;
        }
        problemBanner.setVisible(false);
        problemBanner.setManaged(false);

        tcpServer = new TcpServer(PORT, message -> Platform.runLater(() -> addActivity(message, false)));
        try {
            tcpServer.start();
            running = true;
        } catch (IOException e) {
            running = false;
            problemText.setText("Could not start server on port " + PORT + ": " + e.getMessage());
            problemBanner.setVisible(true);
            problemBanner.setManaged(true);
            addActivity("Failed to start server on port " + PORT + ": " + e.getMessage(), true);
        }
        refresh();
    }

    @FXML
    private void onStop() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
        running = false;
        clientsBox.getChildren().clear();
        refresh();
    }

    @FXML
    private void onAdd() {
        addActivity("Item added to the catalog: " + nameField.getText().trim(), false);
        nameField.clear();
        descriptionField.clear();
        categoryField.clear();
        priceField.clear();
        
    }

    // ---- screen state ---------------------------------------------------

    /** Makes the whole window match the current state (running or stopped). */
    private void refresh() {
        statusPill.getStyleClass().removeAll("status-running", "status-stopped");
        statusPill.getStyleClass().add(running ? "status-running" : "status-stopped");
        statusIcon.getChildren().setAll(running ? Icons.of("check", 18, "#0e6b57") : Icons.of("stop", 14, "#d43a33"));
        statusText.setText(running ? "Running on 192.168.1.20 : " + PORT : "Stopped");

        startButton.setDisable(running);
        stopButton.setDisable(!running);
        startButton.setGraphic(Icons.of("play", 18, running ? "#5d746d" : "#ffffff"));
        stopButton.setGraphic(Icons.of("stop", 16, running ? "#d43a33" : "#5d746d"));
        startButton.setGraphicTextGap(8);
        stopButton.setGraphicTextGap(8);

        addButton.setDisable(!running || !formIsComplete());
        addButton.setGraphic(Icons.of("plus", 18, addButton.isDisabled() ? "#5d746d" : "#ffffff"));
        addButton.setGraphicTextGap(8);

        boolean nobody = clientsBox.getChildren().isEmpty();
        noClients.setVisible(nobody);
        noClients.setManaged(nobody);
    }

    private boolean formIsComplete() {
        if (nameField.getText().isBlank() || categoryField.getText().isBlank()) {
            return false;
        }
        try {
            return Double.parseDouble(priceField.getText().trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void addClient(String name, String ip) {
        ImageView avatar = new ImageView(new Image(getClass().getResource("images/avatar-gift.png").toExternalForm()));
        avatar.setFitWidth(32);
        avatar.setFitHeight(32);
        avatar.setPreserveRatio(true);
        avatar.setClip(new Circle(16, 16, 16));

        Label nameLabel = new Label(name);
        nameLabel.getStyleClass().add("client-name");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label ipLabel = new Label(ip);
        ipLabel.getStyleClass().add("client-ip");
        Label since = new Label("since " + LocalTime.now().format(MINUTES));
        since.getStyleClass().add("client-since");

        HBox row = new HBox(12, avatar, nameLabel, spacer, ipLabel, since);
        row.setAlignment(Pos.CENTER_LEFT);
        clientsBox.getChildren().add(row);
        addActivity(name + " signed in", false);
    }

    private void addActivity(String text, boolean error) {
        Label time = new Label(LocalTime.now().format(SECONDS));
        time.getStyleClass().add("activity-time");
        Label message = new Label(text);
        message.getStyleClass().add("activity-text");
        message.setWrapText(true);
        if (error) {
            message.getStyleClass().add("activity-error");
        }
        HBox row = new HBox(10, time, message);
        row.setAlignment(Pos.TOP_LEFT);
        activityBox.getChildren().add(row);
        activityScroll.layout();
        activityScroll.setVvalue(1.0);
    }
}
