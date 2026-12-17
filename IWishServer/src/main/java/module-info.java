module com.mycompany.iwishserver {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.iwishserver to javafx.fxml;
    exports com.mycompany.iwishserver;
}
