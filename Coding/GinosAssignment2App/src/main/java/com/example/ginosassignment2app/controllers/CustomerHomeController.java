package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.ServiceContainer;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CustomerHomeController  {

    public CustomerHomeController(ServiceContainer serviceContainer) {
        /// GROUP EFFORT
    }
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
