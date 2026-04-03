package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

/**
 * This class handles all interactions between the user and AccountCreationView to services (buisness logic).
 */
public class AccountCreationController {
    private final IAccountCreationService accountCreationService;
    private final ISessionManager sessionManager;

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param accountCreationService - The IAccountCreationService object from the service container
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public AccountCreationController(IAccountCreationService accountCreationService, ISessionManager pSessionManager) {
        this.accountCreationService = accountCreationService;
        this.sessionManager = pSessionManager;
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
     *
     * @param event
     */
    @FXML
    private void register(ActionEvent event){

        //Reads user input from the GUI
        String username = usernameInput.getText();
        String password = passwordInput.getText();
        String confirm =  passwordConfirmInput.getText();

        ///Check that on registration the fields are filled before continuing
        if(username.isEmpty() || password.isEmpty() || confirm.isEmpty()){
            showError("Please Fill in all Fields");
            return;
        }

        //checks to see if the confirmPassword and password are the same
        if (!password.equals(confirm)){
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
            App.changeScene("FXML/customerHome.fxml");
        }catch (IOException e)
        {
            /// Add Error code here
        }

    }




    //following classes allow error and success messages to appear

    private void showSuccess(String message){
        if (successLabel != null){
            successLabel.setText(message);
        }
        if (errorLabel != null){
            errorLabel.setText("");
        }
    }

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
