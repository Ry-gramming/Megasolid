package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;

import com.example.ginosassignment2app.utils.GlobalValues;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

/**
 * This class handles all interactions between the user and WelcomeView
 * This is the first screen present on application load.
 */
public class WelcomeController {
    private final SceneManager sceneManager = App.getSceneManager();


    public WelcomeController() {}

    /**
     * This method is executed when the user clicks the proceed to login button.
     * The user is redirected to the login screen.
     * @param event - onClick event
     */
    @FXML
    private void proceedToLogin(ActionEvent event){

            sceneManager.changeScene(GlobalValues.LOGIN_FXML);

    }

    /**
     * This method is executed when the user clicks the proceed to register button.
     * The user is redirected to the register screen.
     * @param event
     */
    @FXML
    private void proceedToRegister(ActionEvent event){
        System.out.println("clicked");
        sceneManager.changeScene(GlobalValues.REGISTER_FXML);
    }
}
