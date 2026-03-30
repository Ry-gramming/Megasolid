package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdminHomeController {

    private final ISessionManager sessionManager;
    public AdminHomeController(ServiceContainer serviceContainer, ISessionManager pSessionManager) {
        ///  RYAN MAINLY (Transaction VIEW)
        this.sessionManager = pSessionManager;
    }

    @FXML
    private void goToTransactionViewer(){
        App.changeScene("/com/example/ginosassignment2app/FXML/transactionViewer.fxml");
    }
}
