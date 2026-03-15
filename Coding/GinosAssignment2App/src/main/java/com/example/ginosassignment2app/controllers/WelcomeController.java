package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class WelcomeController {

    public WelcomeController(ServiceContainer serviceContainer) {

    }

    @FXML
    private void proceedToLogin(ActionEvent event){
        System.out.println("clicked");
        App.changeScene("/com/example/ginosassignment2app/FXML/login.fxml");

    }
}
