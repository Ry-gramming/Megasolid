package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.fxml.FXML;

import javafx.scene.layout.BorderPane;
import javafx.scene.text.TextFlow;

/**
 * This class handles all interactions between the user and AdminHomeView to services (buisness logic).
 */
public class AdminHomeController {

    private final ISessionManager sessionManager;
    private final SceneManager sceneManager = App.getSceneManager();

    public AdminHomeController(ISessionManager pSessionManager) {
        ///  RYAN MAINLY (Transaction VIEW)
        this.sessionManager = pSessionManager;
    }

    @FXML
    private TextFlow textFlow;
    @FXML
    private BorderPane borderPane;

    private void updateTextWrap(){
        textFlow.maxWidthProperty().bind(borderPane.widthProperty().subtract(10));
        textFlow.minWidth(borderPane.getWidth());
    }

    /**
     * This method is executed on sceneload.
     * If no user is found in the sessionManager the user is redirected to the welcome screen.
     */
    @FXML
    private void initialize(){
        updateTextWrap();
        if (sessionManager.getCurrentUser() == null){
            sceneManager.changeScene(GlobalValues.WELCOME_FXML);
        }
        else if (sessionManager.getCurrentUser().getAccessLevel() != AccessLevel.ADMIN){
            sceneManager.changeScene(GlobalValues.CUSTOMER_HOME_FXML);
        }
    }

    /**
     * This method is executed when the user clicks the view transaction log button.
     * The user is redirected to the transaction log viewer.
     */
    @FXML
    private void goToTransactionViewer(){
        sceneManager.changeScene(GlobalValues.TRANSACTION_VIEW_FXML);
    }
    @FXML
    private void logout(){
        sessionManager.logout();
        sceneManager.changeScene(GlobalValues.WELCOME_FXML);
    }
}
