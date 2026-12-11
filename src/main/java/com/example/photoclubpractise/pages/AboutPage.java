package com.example.photoclubpractise.pages;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Builds the About page shown in the center of the application window. */
public class AboutPage {

    public static VBox create() {
        Label title = new Label("About PhotoClub");
        Label description = new Label(
                "We meet to share photography, go on photo walks, and organize exhibitions."
        );
        Label aboutus = new Label("We are a newborn javafx app that is being developed to practise and learn ");
        description.setWrapText(true);
        description.setMaxWidth(500);

        VBox page = new VBox(16, title, description, aboutus);
        page.setAlignment(Pos.CENTER);
        return page;
    }
}
