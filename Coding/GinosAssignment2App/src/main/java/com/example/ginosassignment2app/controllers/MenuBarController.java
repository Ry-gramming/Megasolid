package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ToolBar;

public class MenuBarController{

    private final ISessionManager sessionManager;

    @FXML
    private ToolBar toolBar;

    public MenuBarController (ISessionManager pSessionManager) {
        this.sessionManager = pSessionManager;
    }
    @FXML
    private void initialize(){
        if(sessionManager.getCurrentUser() == null){
            toolBar.isDisable();

        }
    }

    @FXML
    private void goHome(){
        App.changeScene("/com/example/ginosassignment2app/FXML/customerHome.fxml");
    }

    @FXML
    private void goMenu(){
        App.changeScene("/com/example/ginosassignment2app/FXML/productMenu.fxml");
    }

    @FXML
    private void goCart(){
        App.changeScene("/com/example/ginosassignment2app/FXML/cart.fxml");
    }

    @FXML
    private void goAccount(){
        App.changeScene("/com/example/ginosassignment2app/FXML/accountManagementView.fxml");
    }

    @FXML
    private void logout(){
        sessionManager.logout();
        App.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");

    }

}
