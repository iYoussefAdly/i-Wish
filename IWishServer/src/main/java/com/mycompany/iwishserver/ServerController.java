package com.mycompany.iwishserver;

import com.mycompany.common.ui.ConfirmDialog;
import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishserver.catalog.CatalogPictureService;
import com.mycompany.iwishserver.catalog.CatalogService;
import com.mycompany.iwishserver.db.Database;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.util.Duration;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

public class ServerController {

    private static final int PORT = TcpServer.PORT;
    private static final DateTimeFormatter MINUTES = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);
    private static final String PICTURE_HINT = "Click the picture to choose a photo from this computer.";
    private final Map<Long, Image> thumbnails = new HashMap<>();

    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;
    @FXML
    private StackPane problem;
    @FXML
    private Label problemTitle;
    @FXML
    private Button problemButton;

    // Keeps "Starting..." on screen long enough to be seen, even when the attempt fails at once.
    private final PauseTransition retryDelay = new PauseTransition(Duration.seconds(1));
    @FXML
    private Label problemText;
    @FXML
    private TextField searchField;
    @FXML
    private Label catalogMessage;
    @FXML
    private ListView<CatalogItemDto> catalogList;
    @FXML
    private Label catalogEmpty;

    @FXML
    private TextField nameField;
    @FXML
    private Label nameError;
    @FXML
    private TextField descriptionField;
    @FXML
    private ComboBox<String> categoryBox;
    @FXML
    private Label categoryError;
    @FXML
    private TextField priceField;
    @FXML
    private Label priceError;
    @FXML
    private Button pictureButton;
    @FXML
    private SVGPath pictureIcon;
    @FXML
    private ImageView picturePreview;
    @FXML
    private Label pictureText;
    @FXML
    private Button removePictureButton;
    @FXML
    private Label formMessage;
    @FXML
    private Button addButton;
    @FXML
    private VBox onlineBox;
    @FXML
    private ListView<String> activity;

    private boolean running = false;
    private TcpServer tcpServer;
    private final CatalogService catalogService = new CatalogService();
    private final Set<Long> hidden = new HashSet<>();
    private File selectedPicture;

    private record OnlineClient(HBox row, Label nameLabel, ImageView avatarView) {

    }

    private final Map<String, OnlineClient> onlineClients = new ConcurrentHashMap<>();

    // ===== Lifecycle =====
    @FXML
    private void initialize() {
        categoryBox.getItems().setAll("Electronics", "Home", "Games", "Art", "Fashion", "Beauty");
        // the Add button depends on these fields, so it is checked again whenever one changes
        nameField.textProperty().addListener((o, a, b) -> refresh());
        categoryBox.valueProperty().addListener((o, a, b) -> refresh());
        priceField.textProperty().addListener((o, a, b) -> refresh());
        searchField.textProperty().addListener((o, a, b) -> loadCatalog());
        catalogList.setCellFactory(list -> new CatalogCell());

        // these labels take no space while they are empty
        for (Label label : List.of(catalogMessage, nameError, categoryError, priceError, formMessage)) {
            label.managedProperty().bind(label.textProperty().isNotEmpty());
            label.visibleProperty().bind(label.textProperty().isNotEmpty());
        }
        formMessage.getStyleClass().add("field-error");

        Rectangle clip = new Rectangle(120, 80);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        picturePreview.setClip(clip);
        refresh();
    }

    public void shutdown() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
        Database.stop();
        running = false;
    }

    // ===== Server start / stop =====
    @FXML
    private void onStart() {
        if (running) {
            return;
        }
        clearFormErrors();
        setShown(problem, false);

        tcpServer = new TcpServer(
                PORT,
                message -> Platform.runLater(() -> addActivity(message, false)),
                client -> Platform.runLater(() -> addClient(client)),
                client -> Platform.runLater(() -> removeClient(client)),
                (client, name, avatarImage) -> Platform.runLater(() -> setClientName(client, name, avatarImage)));
        try {
            Database.start();
            tcpServer.start();
            running = true;
            importBundledPictures();
            loadCatalog();
        } catch (Exception e) {
            if (tcpServer != null) {
                tcpServer.stop();
            }
            Database.stop();
            running = false;
            String reason = String.valueOf(e.getMessage()).replace(": bind", "");
            showProblem("Server didn't start",
                    "Could not start server on port " + PORT + ": " + reason, "Try again");
            addActivity("Failed to start server on port " + PORT + ": " + reason, true);
        }
        refresh();
    }

    @FXML
    private void onStop() {
        clearFormErrors();
        setShown(problem, false);
        if (tcpServer != null) {
            tcpServer.stop();
        }
        Database.stop();
        running = false;
        onlineBox.getChildren().clear();
        activity.getItems().clear();
        onlineClients.clear();
        thumbnails.clear();
        loadCatalog(); // database is closed now, so this empties the list
        refresh();
    }

    private void refresh() {
        clearFixedErrors();
        startButton.setDisable(running);
        stopButton.setDisable(!running);
        setIcon(startButton, "play", 18, running ? "#5d746d" : "#ffffff");
        setIcon(stopButton, "stop", 16, running ? "#d43a33" : "#5d746d");

        boolean canAdd = running && formIsComplete();
        addButton.getStyleClass().remove("form-inactive");
        if (!canAdd) {
            addButton.getStyleClass().add("form-inactive");
        }
        setIcon(addButton, "plus", 18, canAdd ? "#ffffff" : "#5d746d");
    }

    private void setIcon(Button button, String icon, int size, String color) {
        button.setGraphic(Icons.of(icon, size, color));
        button.setGraphicTextGap(8);
    }

    // ===== Add gift form =====
    @FXML
    private void onAdd() {
        formMessage.setText("");
        if (!running) {
            showProblem("Server is stopped", "Start the server before adding a gift", "Start server");
            return;
        }
        if (!validateForm()) {
            return;
        }
        try {
            CatalogItemDto created = catalogService.add(
                    nameField.getText(),
                    descriptionField.getText(),
                    categoryBox.getValue(),
                    priceField.getText(),
                    null);
            try {
                CatalogPictureService.save(created.itemId(), Files.readAllBytes(selectedPicture.toPath()));
            } catch (Exception e) {
                catalogService.delete(created.itemId());
                throw e;
            }
            resetForm();
            loadCatalog();
            Notifier.broadcast("CATALOG_CHANGED");
            addActivity("Added to catalog: " + created.name(), false);
            showAlert(Alert.AlertType.INFORMATION, "Gift added", null,
                    created.name() + " was added to the catalog.");
        } catch (Exception e) {
            formMessage.setText("Could not add item: " + e.getMessage());
            addActivity("Add item failed: " + e.getMessage(), true);
        }
    }

    private void resetForm() {
        nameField.clear();
        descriptionField.clear();
        categoryBox.getSelectionModel().clearSelection();
        priceField.clear();
        clearPicture();
        clearFormErrors();
    }

    @FXML
    private void choosePicture(ActionEvent event) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose a gift picture");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif"));
        Window window = catalogList.getScene().getWindow();
        File file = chooser.showOpenDialog(window);
        if (file == null) {
            return;
        }
        if (file.length() > 8L * 1024 * 1024) {
            setPictureError("Picture is too large (max 8 MB).");
            return;
        }
        Image preview = new Image(file.toURI().toString(), 480, 480, true, true);
        if (preview.isError()) {
            setPictureError("Could not read this image file.");
            return;
        }
        formMessage.setText("");
        selectedPicture = file;
        showPicture(preview);
    }

    @FXML
    private void removePicture(ActionEvent event) {
        clearPicture();
    }

    private void clearPicture() {
        selectedPicture = null;
        showPicture(null);
    }

    /**
     * Shows the chosen picture, or the empty tile when image is null.
     */
    private void showPicture(Image image) {
        picturePreview.setImage(image);
        if (image != null) {
            cropPicture(image);
        }
        setShown(pictureIcon, image == null);
        setShown(removePictureButton, image != null);
        setPictureError(null);
        refresh();
    }

    /**
     * Crops from the centre to the tile's 3:2 shape, so nothing is stretched.
     */
    private void cropPicture(Image image) {
        double w = Math.min(image.getWidth(), image.getHeight() * 1.5);
        double h = w / 1.5;
        picturePreview.setViewport(new Rectangle2D(
                (image.getWidth() - w) / 2, (image.getHeight() - h) / 2, w, h));
    }

    // ===== Catalog list actions =====
    private void loadCatalog() {
        if (!Database.isStarted()) {
            catalogList.getItems().clear();
            catalogMessage.setText("");
            catalogEmpty.setText("Start the server to see the catalog.");
            return;
        }
        try {
            String text = searchField.getText();
            List<CatalogItemDto> items = (text == null || text.isBlank())
                    ? catalogService.findAll()
                    : catalogService.search(text);
            hidden.clear();
            hidden.addAll(catalogService.hiddenIds());
            catalogList.getItems().setAll(items);
            catalogList.refresh();
            catalogMessage.setText("");
            catalogEmpty.setText(items.isEmpty() ? "No gift matches your search." : "");
        } catch (Exception e) {
            catalogMessage.setText("Could not load catalog: " + e.getMessage());
            addActivity("Catalog load failed: " + e.getMessage(), true);
        }
    }

    private void confirmDelete(CatalogItemDto item) {
        if (!ConfirmDialog.show(catalogList.getScene().getWindow(),
                "Delete \"" + item.name() + "\"?",
                "It will be removed from the database. This cannot be undone.", "Delete")) {
            return;
        }
        try {
            catalogService.delete(item.itemId());
            Notifier.broadcast("CATALOG_CHANGED");
            addActivity("Item deleted from catalog: " + item.name(), false);
            loadCatalog();
            showAlert(Alert.AlertType.INFORMATION, "Gift deleted", null,
                    item.name() + " was deleted.");
        } catch (Exception e) {
            boolean inWishList = String.valueOf(e.getMessage()).contains("foreign key constraint");
            showAlert(Alert.AlertType.ERROR, "Delete failed", null, inWishList
                    ? "\"" + item.name() + "\" is used in a wish list, so it cannot be deleted. "
                    + "You can hide it instead."
                    : "Could not delete item: " + e.getMessage());
            addActivity("Delete failed: " + e.getMessage(), true);
        }
    }

    private void setHidden(CatalogItemDto item, boolean hide) {
        if (hide && !ConfirmDialog.show(catalogList.getScene().getWindow(),
                "Hide \"" + item.name() + "\"?",
                "Users will not see it in the catalog.", "Hide")) {
            return;
        }
        try {
            catalogService.setHidden(item.itemId(), hide);
            Notifier.broadcast("CATALOG_CHANGED");
            addActivity(item.name() + (hide ? " hidden" : " shown"), false);
            loadCatalog();
            showAlert(Alert.AlertType.INFORMATION, hide ? "Gift hidden" : "Gift shown", null,
                    item.name() + (hide ? " is now hidden from users."
                    : " is visible to users again."));
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Visibility failed", null,
                    "Could not change visibility: " + e.getMessage());
        }
    }

    // ===== Validation and messages =====
    /**
     * Marks each invalid field; returns true when all are valid.
     */
    private boolean validateForm() {
        String nameMsg = nameField.getText().isBlank() ? "Enter a gift name" : null;
        setFieldError(nameField, nameError, nameMsg);
        String categoryMsg = categoryBox.getValue() == null ? "Choose a category" : null;
        setFieldError(categoryBox, categoryError, categoryMsg);
        setPictureError(selectedPicture == null ? "Choose a picture for the gift" : null);
        setFieldError(priceField, priceError, priceProblem());
        return formIsComplete();
    }

    private boolean formIsComplete() {
        return !nameField.getText().isBlank()
                && categoryBox.getValue() != null
                && selectedPicture != null
                && priceProblem() == null;
    }

    private String priceProblem() {
        String text = priceField.getText().trim();
        if (text.isEmpty()) {
            return "Enter a price in EGP.";
        }
        BigDecimal price;
        try {
            price = new BigDecimal(text);
        } catch (NumberFormatException e) {
            return "Price must be a number (e.g. 120 or 120.50).";
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            return "Price must be greater than zero.";
        }
        if (price.scale() > 2) {
            return "Price can have at most 2 decimal places.";
        }
        if (price.compareTo(new BigDecimal("99999999.99")) > 0) {
            return "Price is too large (max 99999999.99 EGP).";
        }
        return null;
    }

    /**
     * Removes the errors of fields that the user has fixed.
     */
    private void clearFixedErrors() {
        if (!nameField.getText().isBlank()) {
            setFieldError(nameField, nameError, null);
        }
        if (categoryBox.getValue() != null) {
            setFieldError(categoryBox, categoryError, null);
        }
        if (priceProblem() == null) {
            setFieldError(priceField, priceError, null);
        }
    }

    private void clearFormErrors() {
        setFieldError(nameField, nameError, null);
        setFieldError(categoryBox, categoryError, null);
        setFieldError(priceField, priceError, null);
        setPictureError(null);
        formMessage.setText("");
    }

    private void setFieldError(Control field, Label errorLabel, String message) {
        errorLabel.setText(message == null ? "" : message);
        field.getStyleClass().remove("input-invalid");
        if (message != null) {
            field.getStyleClass().add("input-invalid");
        }
    }

    private void setPictureError(String message) {
        pictureButton.getStyleClass().remove("input-invalid");
        pictureText.getStyleClass().remove("picture-text-error");
        if (message != null) {
            pictureButton.getStyleClass().add("input-invalid");
            pictureText.getStyleClass().add("picture-text-error");
            pictureText.setText(message);
        } else {
            pictureText.setText(selectedPicture == null ? PICTURE_HINT : selectedPicture.getName());
        }
    }

    private void showProblem(String title, String message, String action) {
        problemTitle.setText(title);
        problemText.setText(message);
        problemButton.setText(action);
        problemButton.setDisable(false);
        setShown(problem, true);
        problemButton.requestFocus();
    }

    @FXML
    private void retryStart() {
        problemButton.setDisable(true);
        problemButton.setText("Starting...");
        retryDelay.setOnFinished(e -> {
            onStart();
            if (!running) {
                problemText.setText("Still can't start the server on port " + PORT + ".");
            }
        });
        retryDelay.playFromStart();
    }

    @FXML
    private void closeProblem() {
        retryDelay.stop();
        setShown(problem, false);
    }

    private void setShown(Node node, boolean shown) {
        node.setVisible(shown);
        node.setManaged(shown);
    }

    // ===== Alerts and activity log =====
    /**
     * Success and error dialogs, in the same style as the confirmations.
     */
    private void showAlert(Alert.AlertType type, String title, String header, String message) {
        ConfirmDialog.info(catalogList.getScene().getWindow(), title, message);
    }

    private void addActivity(String text, boolean error) {
        String line = LocalTime.now().format(MINUTES) + "  " + text;
        activity.getItems().add(line);
        activity.scrollTo(activity.getItems().size() - 1);
    }

    // ===== Online clients =====
    private void addClient(String clientAddress) {
        ImageView avatar = new ImageView(loadAvatarImage(null));
        avatar.setFitWidth(32);
        avatar.setFitHeight(32);
        avatar.setPreserveRatio(true);
        avatar.setClip(new Circle(16, 16, 16));

        Label nameLabel = new Label("Guest");
        nameLabel.getStyleClass().add("client-name");

        HBox row = new HBox(12, avatar, nameLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        onlineClients.put(clientAddress, new OnlineClient(row, nameLabel, avatar));
    }

    private void removeClient(String clientAddress) {
        OnlineClient client = onlineClients.remove(clientAddress);
        if (client != null) {
            onlineBox.getChildren().remove(client.row());
        }
    }

    private void setClientName(String clientAddress, String displayName, String avatarImage) {
        OnlineClient client = onlineClients.get(clientAddress);
        if (client != null) {
            client.nameLabel().setText(displayName);
            Image img = loadAvatarImage(avatarImage);
            if (img != null) {
                client.avatarView().setImage(img);
            }
            if (!onlineBox.getChildren().contains(client.row())) {
                onlineBox.getChildren().add(client.row());
            }
            addActivity(displayName + " signed in  ", false);
        }
    }

    private Image loadAvatarImage(String avatarImage) {
        String file = (avatarImage == null || avatarImage.isBlank() || "null".equalsIgnoreCase(avatarImage))
                ? "avatar-gift.svg"
                : avatarImage.trim();
        file = file.substring(file.lastIndexOf('/') + 1).replace(".png", ".svg");

        var url = getClass().getResource("images/avatars/" + file);
        if (url == null) {
            url = getClass().getResource("images/avatars/avatar-gift.svg");
        }
        if (url == null) {
            return null;
        }
        var document = new com.github.weisj.jsvg.parser.SVGLoader().load(url);
        if (document == null) {
            return null;
        }

        int size = 128;
        var buffer = new java.awt.image.BufferedImage(size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        var g = buffer.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        document.render((java.awt.Component) null, g,
                new com.github.weisj.jsvg.view.ViewBox(0, 0, size, size));
        g.dispose();
        return javafx.embed.swing.SwingFXUtils.toFXImage(buffer, null);
    }

    private Image thumbnail(long itemId) {
        if (!Database.isStarted()) {
            return new Image(getClass().getResource("images/bow.png").toExternalForm());
        }
        return thumbnails.computeIfAbsent(itemId, id -> {
            byte[] data = CatalogPictureService.get(id);
            if (data == null || data.length == 0) {
                return new Image(getClass().getResource("images/bow.png").toExternalForm());
            }
            return new Image(new ByteArrayInputStream(data), 112, 112, true, true);
        });
    }

    private void importBundledPictures() {
        for (CatalogItemDto item : catalogService.findAll()) {
            if (item.image() == null || CatalogPictureService.get(item.itemId()) != null) {
                continue;
            }
            try (InputStream in = getClass().getResourceAsStream("images/" + item.image())) {
                if (in != null) {
                    CatalogPictureService.save(item.itemId(), in.readAllBytes());
                }
            } catch (IOException e) {
                addActivity("Picture import failed: " + e.getMessage(), true);
            }
        }
    }

    // ===== Catalog list cell =====
    /**
     * One gift row: name and details, price, Hide/Show and Delete.
     */
    private final class CatalogCell extends ListCell<CatalogItemDto> {

        private final Label name = new Label();
        private final Label details = new Label();
        private final Label price = new Label();
        private final Button toggle = new Button();
        private final Button delete = new Button("Delete");
        private final HBox row;
        private final ImageView picture = new ImageView();

        CatalogCell() {
            name.getStyleClass().add("strong");
            details.getStyleClass().add("muted");
            price.getStyleClass().add("strong");
            price.setMinWidth(Label.USE_PREF_SIZE);
            toggle.getStyleClass().add("secondary");
            toggle.setMinWidth(84);
            delete.getStyleClass().add("danger");
            delete.setMinWidth(Button.USE_PREF_SIZE);
            toggle.setOnAction(e -> setHidden(getItem(), !hidden.contains(getItem().itemId())));
            delete.setOnAction(e -> confirmDelete(getItem()));

            VBox text = new VBox(2, name, details);
            text.setMinWidth(0);
            HBox.setHgrow(text, Priority.ALWAYS);
            picture.setFitWidth(56);
            picture.setFitHeight(56);
            picture.setPreserveRatio(true);
            StackPane pictureBox = new StackPane(picture);
            pictureBox.setMinSize(56, 56);
            pictureBox.setMaxSize(56, 56);
            row = new HBox(14, pictureBox, text, price, toggle, delete);
            row.setAlignment(Pos.CENTER_LEFT);
            row.getStyleClass().add("row");
            setPrefWidth(0);
        }

        @Override
        protected void updateItem(CatalogItemDto item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setGraphic(null);
                return;
            }
            picture.setImage(thumbnail(item.itemId()));
            name.setText(item.name());
            String category = item.category() == null ? "No category" : item.category();

            boolean isHidden = hidden.contains(item.itemId());
            details.setText(isHidden ? "Hidden from users  \u00b7  " + category : category);
            toggle.setText(isHidden ? "Show" : "Hide");
            price.setText(item.price().toPlainString() + " EGP");
            setGraphic(row);
        }
    }

}