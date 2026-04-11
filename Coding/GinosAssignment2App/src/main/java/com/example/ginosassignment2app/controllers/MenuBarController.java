package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.Region;

import java.io.IOException;

/**
 * This class is the controller for the menu bar.
 * The menu bar containers the toolbar present on all screens.
 */
public class MenuBarController{

    private final ISessionManager sessionManager;
    private final SceneManager sceneManager = App.getSceneManager();


    @FXML
    public ToolBar toolBar;

    @FXML
    private Region spacer;

    /**
     * This constructor retrieves the sessionManager from the service container and assigns it to the controller variable.
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public MenuBarController (ISessionManager pSessionManager) {
        this.sessionManager = pSessionManager;
    }

    /**
     * This method is executed on scene load.
     * If no user is found in the sessionManager the toolbar is disabled.
     * Ensures the user is logged in before allowing them to access the menu bar.
     */
    @FXML
    private void initialize(){

        spacer.setMinHeight(Region.USE_PREF_SIZE);
        spacer.setMaxHeight(Double.MAX_VALUE);
        spacer.setPrefHeight(Region.USE_COMPUTED_SIZE);
        if(sessionManager.getCurrentUser() == null){
            toolBar.isDisable();
        }
    }

    /**
     * This method is executed when the user clicks the home button.
     * The user is redirected to the customer home screen.
     */
    @FXML
    private void goHome(){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/customerHome.fxml");
        }catch (IOException e){

        }
    }

    @FXML
    private void goMenu(){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/productMenu.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }

    }

    /**
     * This method is executed when the user clicks the cart button.
     * The user is redirected to the cart screen.
     */
    @FXML
    private void goCart(){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/cart.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * This method is executed when the user clicks the account button.
     * The user is redirected to the account management screen.
     */
    @FXML
    private void goAccount(){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/accountManagementView.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * This method is executed when the user clicks the logout button.
     * Calls the logout method from the sessionManager and redirects the user to the welcome screen.
     */
    @FXML
    private void logout(){
        sessionManager.logout();
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }

    }

}
