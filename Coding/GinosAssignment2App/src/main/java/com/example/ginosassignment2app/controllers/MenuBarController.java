package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import javafx.fxml.FXML;

public class MenuBarController {

    @FXML
    private void goHome(){
        App.changeScene("com/example/ginosassignment2app/FXML/customerHome.fxml");
    }

    @FXML
    private void goMenu(){
        App.changeScene("com/example/ginosassignment2app/FXML/menu.fxml");
    }

    @FXML
    private void goCart(){
        App.changeScene("com/example/ginosassignment2app/FXML/cart.fxml");
    }

    @FXML
    private void goAccount(){
        App.changeScene("com/example/ginosassignment2app/FXML/account.fxml");
    }

    @FXML
    private void logout(){
        App.changeScene("com/example/ginosassignment2app/FXML/welcome.fxml");
    }

}
