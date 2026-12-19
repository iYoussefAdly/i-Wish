module com.mycompany.iwishserver {
    requires javafx.controls;
    requires javafx.fxml;
    requires Common;
    requires com.google.gson;
    requires java.sql;
    requires com.zaxxer.hikari;
    requires mysql.connector.j;
    requires org.slf4j;
    requires org.slf4j.simple;

    opens com.mycompany.iwishserver to javafx.fxml;
    exports com.mycompany.iwishserver;
}
