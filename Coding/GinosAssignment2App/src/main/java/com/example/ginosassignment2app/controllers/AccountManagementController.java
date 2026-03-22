package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.SessionManager;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class AccountManagementController {


    IAccountManagementService accountManagementService;
    ILoyaltyService loyaltyService;

    public AccountManagementController(ServiceContainer serviceContainer) {
        this.accountManagementService = serviceContainer.getAccountManagementService();
        this.loyaltyService = serviceContainer.getLoyaltyService();
    }

    @FXML
    private Text loyaltyPoints;
    @FXML
    private Text userGreeting;

    @FXML
    private void getLoyaltyPoints(Event event){
        IUser user = SessionManager.INSTANCE.getCurrentUser();

        String points = loyaltyService.retrieveLoyaltyPoints(user);

        userGreeting.setText("Hello, " + user.getUsername() );
        loyaltyPoints.setText(points + " Loyalty Points");
    }
    @FXML
    private void logout(){
        SessionManager.INSTANCE.logout();
        App.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
    }
}
