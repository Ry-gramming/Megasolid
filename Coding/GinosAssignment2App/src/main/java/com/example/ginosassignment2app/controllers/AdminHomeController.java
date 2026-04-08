package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableRow;

import java.io.IOException;

/**
 * This class handles all interactions between the user and AdminHomeView to services (buisness logic).
 */
public class AdminHomeController {

    private final ISessionManager sessionManager;

    public AdminHomeController(ISessionManager pSessionManager) {
        ///  RYAN MAINLY (Transaction VIEW)
        this.sessionManager = pSessionManager;
    }

    /**
     * This method is executed on scene load.
     * If no user is found in the sessionManager the user is redirected to the welcome screen.
     */
    @FXML
    private void initialize(){
        if (sessionManager.getCurrentUser() == null){
            try {
                App.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }

    /**
     * This method is executed when the user clicks the view transaction log button.
     * The user is redirected to the transaction log viewer.
     */
    @FXML
    private void goToTransactionViewer(){
        try {
            App.changeScene("/com/example/ginosassignment2app/FXML/transactionViewer.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
