package com.example.ginosassignment2app;

import javafx.application.Application;

import javafx.scene.control.Alert;
import javafx.stage.Stage;


import java.io.IOException;


/***
 *  This class is the main class of the application.
 */
public class App extends Application {
    /**
     * The scene manager object
     */
    private static SceneManager sceneManager;


    /**
     * This method is called by the JavaFX runtime to start the application.
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     */
    @Override
    public void start(Stage stage) {


            ServiceContainer serviceContainer = new ServiceContainer();
            ControllerFactory controllerFactory = new ControllerFactory(serviceContainer);
            sceneManager = new SceneManager(stage, controllerFactory, serviceContainer);



            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
            stage.setTitle("Gino's Cafe");
            stage.setResizable(true);
            stage.show();



    }
    public static SceneManager getSceneManager() {
        return sceneManager;
    }
}
