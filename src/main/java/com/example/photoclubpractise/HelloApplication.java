package com.example.photoclubpractise;

import com.example.photoclubpractise.components.Footer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        BorderPane root = fxmlLoader.load();
        root.setBottom(new Footer());
        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(
                HelloApplication.class.getResource("/assets/style.css").toExternalForm()
        );
        stage.setTitle("PhotoClub Practice");
        stage.setScene(scene);
        stage.show();
    }
}
