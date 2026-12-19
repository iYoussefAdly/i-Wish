package com.mycompany.iwishserver;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/com/mycompany/iwishserver/fxml/server.fxml"));
        Parent root = fxmlLoader.load();
        ServerConsoleController controller = fxmlLoader.getController();

        scene = new Scene(root, 1100, 760);
        stage.setScene(scene);
        scene.getStylesheets().add(
                App.class.getResource(
                        "/com/mycompany/iwishserver/css/style.css"
                ).toExternalForm()
        );
        stage.setOnCloseRequest(event -> controller.shutdown());
        stage.show();

    }
    
 

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource( "/com/mycompany/iwishserver/fxml/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}