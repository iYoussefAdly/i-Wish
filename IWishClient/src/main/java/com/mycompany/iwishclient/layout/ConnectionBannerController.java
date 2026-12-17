package com.mycompany.iwishclient.layout;

import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class ConnectionBannerController {

    @FXML
    private HBox banner;

    @FXML
    private void initialize() {
        hide();
    }

    public void show() {
        banner.setVisible(true);
        banner.setManaged(true);
    }

    public void hide() {
        banner.setVisible(false);
        banner.setManaged(false);
    }
}
