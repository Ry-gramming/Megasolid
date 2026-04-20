package com.example.ginosassignment2app;

import javafx.application.Application;

import javafx.stage.Stage;


import java.io.IOException;


/***
 *  This class is the main class of the application.
 */
public class App extends Application {
    /// SERVICE CONTAINER USED IN APPLICATION
    private static SceneManager sceneManager;


    /**
     * This method is called by the JavaFX runtime to start the application.
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * @throws IOException - Throws an exception if the welcome.fxml file cannot be accessed.
     */
    @Override
    public void start(Stage stage) {
        try{
            ServiceContainer serviceContainer = new ServiceContainer();
            ControllerFactory controllerFactory = new ControllerFactory(serviceContainer);

            sceneManager = new SceneManager(stage, controllerFactory,serviceContainer);
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/transactionViewer.fxml");
            stage.setTitle("Gino's Cafe");
            stage.setResizable(true);
            stage.show();
        }catch (IOException e){
            Stage stage1 = new Stage();
            stage1.setTitle("Error");
            stage1.show();
        }
    }
    public static SceneManager getSceneManager() {
        return sceneManager;
    }
}
