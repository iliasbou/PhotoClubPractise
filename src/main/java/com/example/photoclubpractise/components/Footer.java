package com.example.photoclubpractise.components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/** A reusable footer for the PhotoClub window. */
public class Footer extends HBox {

    public Footer() {
        setAlignment(Pos.CENTER);
        getStyleClass().add("footer");
        getChildren().add(new Label("PhotoClub · Learn, explore, capture"));
    }
}
