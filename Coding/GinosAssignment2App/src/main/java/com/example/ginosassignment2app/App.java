package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.LoginController;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.SessionManager;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.JSONReader;
import com.example.ginosassignment2app.utils.JSONWriter;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

import java.io.File;
import java.io.IOException;
import java.util.List;

/***
 *  This class is the main class of the application.
 */
public class App extends Application {

    /// JavaFx STAGE USED IN APPLICATION
    private static Stage stage;
    /// SERVICE CONTAINER USED IN APPLICATION
    private static final ServiceContainer serviceContainer = new ServiceContainer();

    private static String fontSize = "32px";
    /**
     * This method is called by the JavaFX runtime to start the application.
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * @throws IOException - Throws an exception if the welcome.fxml file cannot be accessed.
     */
    @Override
    public void start(Stage stage) {
        try{
            Application.setUserAgentStylesheet(null);
            App.stage = stage;
            /// Loads the fxml file
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("FXML/welcome.fxml"));
            fxmlLoader.setControllerFactory(new ControllerFactory(serviceContainer));

            Parent root = fxmlLoader.load();

            Scene scene = new Scene(root);
            //Allows stage to be resized

            stage.setResizable(true);
            //Changes initial scene to welcome.fxml
            stage.setScene(scene);

            stage.setTitle("Gino's Cafe");
        }catch (Exception e){
            e.printStackTrace();
        }
        stage.show();

    }

    public static void changeFontSize(int size){
        fontSize = size +"px";
        if (stage.getScene() != null){
            stage.getScene().getRoot().setStyle("-fx-font-size: " + fontSize);
            if(!stage.isMaximized()){
                stage.sizeToScene();
                stage.centerOnScreen();
            }
        }
    }

    public static int getFontSize(){
        return Integer.parseInt(fontSize.replace("px", ""));
    }

    public static boolean isMaximized(){
        return stage.isMaximized();
    }

/// https://stackoverflow.com/questions/37200845/how-to-switch-scenes-in-javafx
/// Adapted from this

    /**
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

            /// Stores the parent node of the scene graph in root
            Parent root = fxmlLoader.load();

            root.setStyle("-fx-font-size: " + fontSize + ";");
            /// Creates a scene using the parent node


            /// Sets the scene to the stage
            stage.getScene().setRoot(root);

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
}
