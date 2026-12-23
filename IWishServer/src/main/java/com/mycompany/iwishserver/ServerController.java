package com.mycompany.iwishserver;
import com.mycompany.common.model.CatalogItemDto;
import java.io.IOException;
import java.math.BigDecimal;
import com.mycompany.iwishserver.catalog.CatalogService;
import com.mycompany.iwishserver.db.Database;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;

public class ServerController {

    private static final int PORT = TcpServer.PORT;
    private static final DateTimeFormatter SECONDS = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter MINUTES = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;

    @FXML
    private HBox problem;
    @FXML
    private Label problemText;

    @FXML
    private Tab catalogTab;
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
    private Tab usersTab;
    @FXML
    private VBox onlineBox;
    @FXML
    private ListView<String> activity;

    private boolean running = false;
    private TcpServer tcpServer;
    private final CatalogService catalogService = new CatalogService();
    private final Set<Long> hidden = new HashSet<>();

    @FXML
    private void initialize() {
        categoryBox.getItems().setAll("Electronics", "Home", "Games", "Books", "Fashion");

        // the Add button depends on these fields, so it is checked again whenever one changes
        nameField.textProperty().addListener((o, a, b) -> refresh());
        categoryBox.valueProperty().addListener((o, a, b) -> refresh());
        priceField.textProperty().addListener((o, a, b) -> refresh());
        searchField.textProperty().addListener((o, a, b) -> loadCatalog());
        catalogList.setCellFactory(list -> new CatalogCell());
        catalogMessage.managedProperty().bind(catalogMessage.textProperty().isNotEmpty());
        catalogMessage.visibleProperty().bind(catalogMessage.textProperty().isNotEmpty());
        for (Label err : List.of(nameError, categoryError, priceError)) {
            err.managedProperty().bind(err.textProperty().isNotEmpty());
            err.visibleProperty().bind(err.textProperty().isNotEmpty());
        }
        refresh();
    }

    public void shutdown() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
        Database.stop();
        running = false;
    }

    @FXML
    private void onStart() {
        if (running) {
            return;
        }
        problem.setVisible(false);
        problem.setManaged(false);

        tcpServer = new TcpServer(PORT, message -> Platform.runLater(() -> addActivity(message, false)));
        try {
            Database.start();
            tcpServer.start();
            running = true;
            loadCatalog();
        } catch (IOException e) {
            running = false;
            problemText.setText("Could not start server " + e.getMessage());
            problem.setVisible(true);
            problem.setManaged(true);
            addActivity("Failed to start server on port " + e.getMessage(), true);
        }
        refresh();
    }

    @FXML
    private void onStop() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
        Database.stop();
        running = false;
        onlineBox.getChildren().clear();
        refresh();
    }

    @FXML
    private void onAdd() {
        if (!running) {
            setFormMessage("Start the server before adding a gift.", true);
            return;
        }
        if (!validateForm()) {
            setFormMessage("Fill in all required fields before adding a gift.", true);
            return;
        }
        setFormMessage("", false);
        try {
            CatalogItemDto created = catalogService.add(
                    nameField.getText(),
                    descriptionField.getText(),
                    categoryBox.getValue(),
                    priceField.getText(),
                    null);
            nameField.clear();
            descriptionField.clear();
            categoryBox.getSelectionModel().clearSelection();
            priceField.clear();
            setFieldError(nameField, nameError, null);
            setFieldError(categoryBox, categoryError, null);
            setFieldError(priceField, priceError, null);
            loadCatalog();
            addActivity("Added to catalog: " + created.name() + " (#" + created.itemId() + ")", false);
        } catch (Exception e) {
            setFormMessage("Could not add item: " + e.getMessage(), true);
            addActivity("Add item failed: " + e.getMessage(), true);
        }
    }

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

    /** General dialog for confirmation, success and error alerts; defaults to a single OK button. */
    private Optional<ButtonType> showAlert(Alert.AlertType type, String title,
                                           String header, String message, ButtonType... buttons) {
        ButtonType[] choices = buttons.length == 0 ? new ButtonType[]{ButtonType.OK} : buttons;
        Alert alert = new Alert(type, message, choices);
        alert.setTitle(title);
        alert.setHeaderText(header);
        if (catalogList.getScene() != null) {
            alert.initOwner(catalogList.getScene().getWindow());
        }
        return alert.showAndWait();
    }

    private void confirmDelete(CatalogItemDto item) {
        ButtonType delete = new ButtonType("Delete", ButtonBar.ButtonData.OK_DONE);
        if (showAlert(Alert.AlertType.CONFIRMATION, "Delete gift",
                "Delete \"" + item.name() + "\"?",
                "It will be removed from the database. This cannot be undone.",
                delete, ButtonType.CANCEL).orElse(ButtonType.CANCEL) != delete) {
            return;
        }
        try {
            catalogService.delete(item.itemId());
            addActivity("Item deleted from catalog: " + item.name(), false);
            loadCatalog();
            showAlert(Alert.AlertType.INFORMATION, "Gift deleted", null,
                    item.name() + " was deleted.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Delete failed", null,
                    "Could not delete item: " + e.getMessage());
            addActivity("Delete failed: " + e.getMessage(), true);
        }
    }

    private void setHidden(CatalogItemDto item, boolean hide) {
        try {
            catalogService.setHidden(item.itemId(), hide);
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
            row = new HBox(14, text, price, toggle, delete);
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
            name.setText(item.name());
            String category = item.category() == null ? "No category" : item.category();
     
            boolean isHidden = hidden.contains(item.itemId());
            details.setText(isHidden ? "Hidden from users  \u00b7  " + category : category);
            toggle.setText(isHidden ? "Show" : "Hide");
            price.setText(item.price().toPlainString() + " EGP");
            setGraphic(row);
        }
    }

    private void refresh() {
        clearFixedErrors();
        startButton.setDisable(running);
        stopButton.setDisable(!running);
        startButton.setGraphic(Icons.of("play", 18, running ? "#5d746d" : "#ffffff"));
        stopButton.setGraphic(Icons.of("stop", 16, running ? "#d43a33" : "#5d746d"));
        startButton.setGraphicTextGap(8);
        stopButton.setGraphicTextGap(8);

        boolean canAdd = running && formIsComplete();
        addButton.setDisable(false);
        addButton.getStyleClass().remove("form-inactive");
        if (!canAdd) {
            addButton.getStyleClass().add("form-inactive");
        }
        addButton.setGraphic(Icons.of("plus", 18, canAdd ? "#ffffff" : "#5d746d"));
        addButton.setGraphicTextGap(8);
    }

    private void setFieldError(Control field, Label errorLabel, String message) {
        errorLabel.setText(message == null ? "" : message);
        field.getStyleClass().remove("input-invalid");
        if (message != null) {
            field.getStyleClass().add("input-invalid");
        }
    }

    private void setFormMessage(String text, boolean error) {
        formMessage.setText(text);
        formMessage.getStyleClass().setAll("label");
        if (error) {
            formMessage.getStyleClass().add("field-error");
        }
    }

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

    /** Shows red border + message under each invalid field; returns true when all are valid. */
    private boolean validateForm() {
        String nameMsg = nameField.getText().isBlank() ? "Enter a gift name." : null;
        setFieldError(nameField, nameError, nameMsg);
        String categoryMsg = categoryBox.getValue() == null ? "Choose a category." : null;
        setFieldError(categoryBox, categoryError, categoryMsg);
        setFieldError(priceField, priceError, priceProblem());
        return nameMsg == null && categoryMsg == null && priceProblem() == null;
    }

    private boolean formIsComplete() {
        return !nameField.getText().isBlank()
                && categoryBox.getValue() != null
                && priceProblem() == null;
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
        onlineBox.getChildren().add(row);
        addActivity(name + " signed in", false);
    }

    private void addActivity(String text, boolean error) {
        String line = LocalTime.now().format(SECONDS) + "  " + text + (error ? "  [error]" : "");
        activity.getItems().add(line);
        activity.scrollTo(activity.getItems().size() - 1);
    }

    @FXML
    private void choosePicture(ActionEvent event) {
    }

    @FXML
    private void removePicture(ActionEvent event) {
    }
}
