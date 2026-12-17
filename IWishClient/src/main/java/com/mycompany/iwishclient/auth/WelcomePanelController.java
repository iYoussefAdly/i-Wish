package com.mycompany.iwishclient.auth;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class WelcomePanelController {

    @FXML
    private Label slogan;

    public void setSlogan(String text) {
        slogan.setText(text);
    }
}
