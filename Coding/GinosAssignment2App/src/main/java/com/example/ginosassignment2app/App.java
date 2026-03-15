package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.LoginController;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

import java.io.IOException;

public class App extends Application {

    private static Stage stage;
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

    public static void changeScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml));
            fxmlLoader.setControllerFactory(new ControllerFactory());
            Parent root = fxmlLoader.load();
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
