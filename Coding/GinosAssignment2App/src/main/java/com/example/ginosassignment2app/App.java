package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.LoginController;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.SessionManager;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.JSONReader;
import com.example.ginosassignment2app.utils.JSONWriter;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

import java.io.File;
import java.io.IOException;
import java.util.List;

/***...
 * This class is the main class of the application.
 */
public class App extends Application {

    /// JavaFx STAGE USED IN APPLICATION
    private static Stage stage;
    /// SERVICE CONTAINER USED IN APPLICATION
    private static final ServiceContainer serviceContainer = new ServiceContainer();

    /**...
     * This method is called by the JavaFX runtime to start the application.
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * @throws IOException - Throws an exception if the welcome.fxml file cannot be accessed.
     */
    @Override
    public void start(Stage stage) {
        try{
            App.stage = stage;
            stage.setResizable(true);
            changeScene("FXML/welcome.fxml");
            stage.setTitle("Gino's Cafe");
        }catch (Exception e){
            e.printStackTrace();
        }

    }

/// https://stackoverflow.com/questions/37200845/how-to-switch-scenes-in-javafx
/// Adapted from this

    /**...
     * This method is used to change the scene of the application.
     * @param fxml - The fxml file to be loaded into the scene
     * @throws IOException - Throws an exception if the fxml file cannot be accessed.
     */
    public static void changeScene(String fxml) throws IOException{
        try {
            /// Loads the fxml file
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml));

            /// Sets the controller factory to used the service container as a parameter
            fxmlLoader.setControllerFactory(new ControllerFactory(serviceContainer));

            /// Parses FXML and creates
            Parent root = fxmlLoader.load();

            /// Creates a scene using the fxml file
            Scene scene = new Scene(root);

            /// Sets the scene to the stage
            stage.setScene(scene);


            /// Applies the CSS stlying to esnure correct layout calcualtion
            root.applyCss();

            /// Forces layout calculations to be preformed on accurate sizes using fxml scene root to esnure for later size stage calcualtion
            root.layout();

            /// Calculates the preferred screen size based on IU elements
            double sceneWidth = root.prefWidth(-1);
            double sceneHeight = root.prefHeight(-1);

            /// Sets minimum size of stage
            stage.setMinWidth(sceneWidth+ 20);
            stage.setMinHeight(sceneHeight + 70);

            /// Sets the size of the stage
            stage.setHeight(sceneHeight + 70);
            stage.setWidth(sceneWidth + 20);

            /// Shows the stage
            stage.show();


        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
