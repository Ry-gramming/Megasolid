package com.example.ginosassignment2app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.IOException;

public class SceneManager {
    private final Stage stage;
    private final ControllerFactory controllerFactory;
    private static String fontSize = "32px";
    public SceneManager(Stage stage, ControllerFactory controllerFactory) {
        this.stage = stage;
        this.controllerFactory = controllerFactory;
    }

    public void changeScene(String fxml) throws IOException {
        try {
            /// Loads the fxml file
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml));

            /// Sets the controller factory to used the service container as a parameter
            fxmlLoader.setControllerFactory(controllerFactory);

            /// Stores the parent node of the scene graph in root
            Parent root = fxmlLoader.load();

            root.setStyle("-fx-font-size: " + fontSize + ";");
            /// Creates a scene using the parent node


            /// Sets the scene to the stage
            if(stage.getScene() == null){
                stage.setScene(new javafx.scene.Scene(root));
            }
            else{
                stage.getScene().setRoot(root);
            }

            root.applyCss();
            root.layout();



            if(!stage.isMaximized()) {
                stage.sizeToScene();
                stage.centerOnScreen();
            }


            /// Shows the stage


        }catch (IOException e){
            e.printStackTrace();
        }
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

    public boolean isMaximized() {
        return stage.isMaximized();
    }

    public int getFontSize() {
        return Integer.parseInt(fontSize.replace("px", ""));
    }
}
