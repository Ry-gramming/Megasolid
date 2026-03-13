package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.LoginController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {


        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("FXML/home.fxml"));
        fxmlLoader.setControllerFactory(new ControllerFactory());
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        stage.setTitle("Gino's Cafe");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
