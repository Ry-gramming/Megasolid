package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.io.IOException;

/**
 * This class handles all interactions between the user and AccountCreationView to services (buisness logic).
 */
public class AccountCreationController {
    private final IAccountCreationService accountCreationService;
    private final SceneManager sceneManager = App.getSceneManager();

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param accountCreationService - The IAccountCreationService object from the service container
     */
    public AccountCreationController(IAccountCreationService accountCreationService) {
        this.accountCreationService = accountCreationService;
    }

    /// CALLUM AND KORBEN

    //HANDLES UPDATING AND DISPLAYING ACCOUNT CREATION VIEW
    //This class will be used to send the userinput to the IAccountCreationService Later


    //START OF KORBEN
    @FXML
    private TextField usernameInput;
    @FXML
    private PasswordField passwordInput;

    @FXML
    private PasswordField passwordConfirmInput;

    @FXML
    private Label errorLabel;

    @FXML
    private Label successLabel;

    /**
     *Clears any error styling from the input fields when the user begins to type
     * @param event
     */
    @FXML
    private void clearErrors(KeyEvent event){
        usernameInput.setStyle("");
        passwordInput.setStyle("");
        passwordConfirmInput.setStyle("");
    }

    /**
     * Handles the registration process when the user clicks the Register button on the opening page
     * <ul>
     *     <li>Read user input</li>
     *     <li>Validate required fields</li>
     *     <li>Checks confirmed password matches password input</li>
     *     <li>Displays success or error messages</li>
     *     <li>Navigate to login page upon successful registration</li>
     * </ul>
     * @param event
     * */
    @FXML
    private void register(ActionEvent event){

        //Reads user input from the GUI
        String username = usernameInput.getText();
        String password = passwordInput.getText();
        String confirm =  passwordConfirmInput.getText();

        if(username.isEmpty() && password.isEmpty()){
            showError("Please Fill in all Fields");
            usernameInput.setStyle("-fx-border-color: '#FF8C8C';");
            passwordInput.setStyle("-fx-border-color: '#FF8C8C';");
            return;
        }
        ///Check that on registration the fields are filled before continuing
        else if(username.isEmpty()){
            usernameInput.setStyle("-fx-border-color: '#FF8C8C';");
            showError("Please Fill in all Fields");
            return;
        }
        else if(password.isEmpty()){
            passwordInput.setStyle("-fx-border-color: '#FF8C8C';");
            showError("Please Fill in all Fields");
            return;
        }


        //checks to see if the confirmPassword and password are the same
        if (!password.equals(confirm)){
            passwordConfirmInput.setStyle("-fx-border-color: '#FF8C8C';");
            showError("Passwords do not match");
            return;
        }



        //makes sure the user enters each fields
        if (!accountCreationService.validate(username, password)){
            showError(accountCreationService.getLastError());
            return;
        }

        //checks if account username doesn't already exist
         boolean registered = accountCreationService.register(username,  password);

        if(!registered){
            showError("Username already exists");
            return;
        }
        showSuccess("Account created successfully!");
        try {
            sceneManager.changeScene(GlobalValues.LOGIN_FXML);
        }catch (IOException e)
        {
            showError("Failed to open login screen");
            e.printStackTrace();
        }

    }




    /**
     * Displays a success message, clearing any other messages
     *
     * @param message the success message to display
     */

    private void showSuccess(String message){
        if (successLabel != null){
            successLabel.setText(message);
        }
        if (errorLabel != null){
            errorLabel.setText("");
        }
    }

    /**
     * Displays an error message, clears any other message
     *
     * @param message the error message to display
     */

    private void showError(String message){
        if (errorLabel != null){
            errorLabel.setText(message);
        }
        if (successLabel != null){
            successLabel.setText("");
        }
    }
    //END OF KORBEN



}
