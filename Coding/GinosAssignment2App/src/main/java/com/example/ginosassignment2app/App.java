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

public class App extends Application {

    private static Stage stage;
    private static final ServiceContainer serviceContainer = new ServiceContainer();
    @Override
    public void start(Stage stage) throws IOException {
        try{App.stage = stage;
        stage.setResizable(false);
        changeScene("FXML/welcome.fxml");
        stage.setTitle("Gino's Cafe");
        }catch (Exception e){
            e.printStackTrace();
        }

    }

/// https://stackoverflow.com/questions/37200845/how-to-switch-scenes-in-javafx
/// Adapted from this
    public static void changeScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml));

            fxmlLoader.setControllerFactory(new ControllerFactory(serviceContainer));
            Parent root = fxmlLoader.load();
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
