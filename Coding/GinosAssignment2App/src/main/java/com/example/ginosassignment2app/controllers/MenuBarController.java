package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.AccessLevel;

import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.Region;



/**
 * This class is the controller for the menu bar.
 * The menu bar containers the toolbar present on all screens.
 * Kensoft PH (2023) https://www.youtube.com/watch?v=KpRb02163tU
 */
public class MenuBarController{

    /**
     * The ISessionManager object from the service container
     */
    private final ISessionManager sessionManager;
    /**
     * The SceneManager object from the App class
     */
    private final SceneManager sceneManager = App.getSceneManager();
    private final ICartService cartService;

    /**
     * The toolbar present on all screens
     */
    @FXML
    public ToolBar toolBar;

    /**
     * The menu button on the toolbar
     */
    @FXML
    private Button menuBtn;

    /**
     * The cart button on the toolbar
     */
    @FXML
    private Button cartBtn;

    /**
     * The spacer used to fill the toolbar
     */
    @FXML
    private Region spacer;

    /**
     * This constructor retrieves the sessionManager from the service container and assigns it to the controller variable.
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public MenuBarController (ISessionManager pSessionManager, ICartService pCartService) {
        this.sessionManager = pSessionManager;
        this.cartService = pCartService;
    }

    /**
     * This method is executed on scene load.
     * If no user is found in the sessionManager the toolbar is disabled.
     * Ensures the user is logged in before allowing them to access the menu bar.
     * If the user is an admin, the menu and cart buttons are disabled.
     */
    @FXML
    private void initialize(){

        try {
            spacer.setMinHeight(Region.USE_PREF_SIZE);
            spacer.setMaxHeight(Double.MAX_VALUE);
            spacer.setPrefHeight(Region.USE_COMPUTED_SIZE);
            if (sessionManager.getCurrentUser() == null) {
                toolBar.isDisable();
            }

            if (sessionManager.getCurrentUser().getAccessLevel() == AccessLevel.ADMIN) {
                cartBtn.setManaged(false);
                menuBtn.setManaged(false);

            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    /**
     * This method is executed when the user clicks the home button.
     * The user is redirected to the customer home screen.
     */
    @FXML
    private void goHome(){
        if(sessionManager.getCurrentUser().getAccessLevel() == AccessLevel.ADMIN){
            sceneManager.changeScene(GlobalValues.ADMIN_HOME_FXML);
            return;
        }
        sceneManager.changeScene(GlobalValues.CUSTOMER_HOME_FXML);
    }

    /**
     * This method is executed when the user clicks the menu button.
     * The user is redirected to the menu screen.
     */
    @FXML
    private void goMenu(){
        sceneManager.changeScene(GlobalValues.MENU_FXML);

    }

    /**
     * This method is executed when the user clicks the cart button.
     * The user is redirected to the cart screen.
     */
    @FXML
    private void goCart(){
        sceneManager.changeScene(GlobalValues.CART_FXML);
    }

    /**
     * This method is executed when the user clicks the account button.
     * The user is redirected to the account management screen.
     */
    @FXML
    private void goAccount(){
        sceneManager.changeScene(GlobalValues.ACCOUNT_MANAGEMENT_FXML);
    }

    /**
     * This method is executed when the user clicks the logout button.
     * Calls the logout method from the sessionManager and redirects the user to the welcome screen.
     */
    @FXML
    private void logout(){
        cartService.clear();
        sessionManager.logout();
        sceneManager.changeScene(GlobalValues.WELCOME_FXML);

    }

}
