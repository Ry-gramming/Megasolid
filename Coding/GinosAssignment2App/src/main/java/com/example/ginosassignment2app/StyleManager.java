package com.example.ginosassignment2app;

import javafx.stage.Stage;

/**
 * This class is used to change the style of the application.
 *
 */
public class StyleManager {
    /**
     * The font size of the application
     */
    private String fontSize;

    /**
     * The stage of the application
     */
    private final Stage stage;

    /**
     * Constructor for the StyleManager class
     * @param stage - The stage of the application
     */
    public StyleManager(Stage stage) {
        fontSize = "32px";

        this.stage = stage;
    }

    /**
     * Changes the font size of the application
     * @param size - The new font size of the application
     */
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

    /**
     * Gets the current font size of the application
     * @return - The current font size of the application
     */
    public int getFontSize() {
        return Integer.parseInt(fontSize.replace("px", ""));
    }
}
