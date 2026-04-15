package com.example.ginosassignment2app;

import javafx.stage.Stage;

public class StyleManager {
    private String fontSize;
    private String theme;
    private Stage stage;

    public StyleManager(Stage stage) {
        fontSize = "32px";
        theme = "light";
        this.stage = stage;
    }

    public void changeFontSize(int size) {
        fontSize = size +"px";
        if (stage.getScene() != null){
            stage.getScene().getRoot().setStyle("-fx-font-size: " + fontSize);
            if(!stage.isMaximized()){
                stage.sizeToScene();
                stage.centerOnScreen();
            }
        }
    }

    public int getFontSize() {
        return Integer.parseInt(fontSize.replace("px", ""));
    }
}
