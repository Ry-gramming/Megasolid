package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdminHomeController {

    public AdminHomeController(ServiceContainer serviceContainer) {
        ///  RYAN MAINLY (Transaction VIEW)
    }

    @FXML
    private void goToTransactionViewer(){
        App.changeScene("/com/example/ginosassignment2app/FXML/transactionViewer.fxml");
    }
}
