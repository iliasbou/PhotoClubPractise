package com.example.photoclubpractise;

import com.example.photoclubpractise.pages.AboutPage;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class HelloController {
    @FXML
    private BorderPane pageRoot;

    @FXML
    private VBox homePage;

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {

        welcomeText.setText("Ready to explore photography?");
    }
    @FXML
    private void showHome() {
        pageRoot.setCenter(homePage);
    }

    @FXML
    private void showAbout() {
        pageRoot.setCenter(AboutPage.create());
    }

}
