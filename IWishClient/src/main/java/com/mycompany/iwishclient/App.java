package com.mycompany.iwishclient;

import java.io.IOException;

import javafx.application.Application;
import javafx.stage.Stage;

import com.mycompany.iwishclient.navigation.SceneManager;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.init(stage);
        SceneManager.showSignIn();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
