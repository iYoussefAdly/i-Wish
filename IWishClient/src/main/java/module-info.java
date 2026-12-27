module com.mycompany.iwishclient {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.base;
    requires Common;
    requires com.google.gson;
    opens com.mycompany.iwishclient to javafx.fxml;
    opens com.mycompany.iwishclient.layout to javafx.fxml;
    opens com.mycompany.iwishclient.auth to javafx.fxml;
    opens com.mycompany.iwishclient.celebration to javafx.fxml;
    opens com.mycompany.iwishclient.friend to javafx.fxml;
    opens com.mycompany.iwishclient.chat to javafx.fxml;
    opens com.mycompany.iwishclient.feature.wishlist to javafx.fxml;
    opens com.mycompany.iwishclient.feature.catalog to javafx.fxml;
    opens com.mycompany.iwishclient.notification to javafx.fxml;
    exports com.mycompany.iwishclient;
}
