module com.mycompany.iwishclient {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.iwishclient to javafx.fxml;
    opens com.mycompany.iwishclient.layout to javafx.fxml;
    opens com.mycompany.iwishclient.auth to javafx.fxml;
     opens com.mycompany.iwishclient.feature.wishlist to javafx.fxml;
    opens com.mycompany.iwishclient.feature.catalog to javafx.fxml;
    exports com.mycompany.iwishclient;
}
