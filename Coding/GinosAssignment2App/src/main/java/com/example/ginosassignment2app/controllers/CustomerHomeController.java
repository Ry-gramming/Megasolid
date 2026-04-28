package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;

import com.example.ginosassignment2app.services.CartService;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

import com.example.ginosassignment2app.utils.GlobalValues;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.layout.BorderPane;
import javafx.scene.text.TextFlow;



/**
 * This class handles all interactions between the user and CustomerHomeView to services (buisness logic).
 */
public class CustomerHomeController  {

    private final ISessionManager sessionManager;
    private final SceneManager sceneManager = App.getSceneManager();
    private final ICartService cartService;


    @FXML
    private TextFlow textFlow;
    @FXML
    private BorderPane borderPane;
    /**
     * This constructor retrieves the sessionManager from the service container and assigns it to the controller variable.
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public CustomerHomeController(ISessionManager pSessionManager, ICartService pCartService) {
        /// GROUP EFFORT
        this.sessionManager = pSessionManager;
        this.cartService = pCartService;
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
            sceneManager.changeScene(GlobalValues.WELCOME_FXML);
        }
    }

    /**
     * This method is executed when the user clicks the account button.
     * The user is redirected to the account management view.
     * @param actionEvent - onClick event
     */
    @FXML
    private void goToAccountView(ActionEvent actionEvent){
        sceneManager.changeScene(GlobalValues.ACCOUNT_MANAGEMENT_FXML);
    }

    /**
     * This method is executed when the user clicks the menu button.
     * The user is redirected to the product menu.
     * @param actionEvent - onClick event
     */
    @FXML
    private void goToMenuView(ActionEvent actionEvent){
        sceneManager.changeScene(GlobalValues.PRODUCT_MENU_FXML);
    }

    @FXML
    private void logout(ActionEvent actionEvent){
        cartService.clear();
        sessionManager.logout();
        sceneManager.changeScene(GlobalValues.WELCOME_FXML);
    }
}
