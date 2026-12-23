module com.mycompany.iwishserver {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.swing;
    requires com.github.weisj.jsvg;
    requires Common;   
    requires java.sql;
    requires com.zaxxer.hikari;
    requires mysql.connector.j;
    requires org.slf4j;
    requires org.slf4j.simple;
     requires com.google.gson;
    
    opens com.mycompany.iwishserver to javafx.fxml;
    exports com.mycompany.iwishserver;
}
