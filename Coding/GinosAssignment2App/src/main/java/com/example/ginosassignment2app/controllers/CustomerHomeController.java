package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.TextFlow;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * This class handles all interactions between the user and CustomerHomeView to services (buisness logic).
 */
public class CustomerHomeController  {

    private ISessionManager sessionManager;
    private final SceneManager sceneManager = App.getSceneManager();


    @FXML
    private TextFlow textFlow;
    @FXML
    private BorderPane borderPane;
    /**
     * This constructor retrieves the sessionManager from the service container and assigns it to the controller variable.
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public CustomerHomeController(ISessionManager pSessionManager) {
        /// GROUP EFFORT
        this.sessionManager = pSessionManager;
    }

    private void updateTextWrap(){
        textFlow.maxWidthProperty().bind(borderPane.widthProperty().subtract(10));
        textFlow.minWidth(borderPane.getWidth());
    }

    /**
     * This method is executed on scene load.
     * If no user is found in the sessionManager the user is redirected to the welcome screen.
     */
    @FXML
    private void initialize(){
        updateTextWrap();
        if(sessionManager.getCurrentUser() == null){
            try {
                sceneManager.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }

    /**
     * This method is executed when the user clicks the account button.
     * The user is redirected to the account management view.
     * @param actionEvent - onClick event
     */
    @FXML
    private void goToAccountView(ActionEvent actionEvent){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/accountManagementView.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * This method is executed when the user clicks the menu button.
     * The user is redirected to the product menu.
     * @param actionEvent - onClick event
     */
    @FXML
    private void goToMenuView(ActionEvent actionEvent){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/productMenu.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
