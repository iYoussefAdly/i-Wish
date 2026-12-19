module com.mycompany.iwishserver {
    requires javafx.controls;
    requires javafx.fxml;
    requires Common;
    requires com.google.gson;

    opens com.mycompany.iwishserver to javafx.fxml;
    exports com.mycompany.iwishserver;
}
