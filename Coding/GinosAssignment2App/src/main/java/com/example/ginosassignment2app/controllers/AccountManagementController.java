package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

/**...
 * This Class Handles interactions between the user and system while in the accountmanagementview
 */
public class AccountManagementController {


    /// Variables created to store reference to the services from the service container.
    IAccountManagementService accountManagementService;
    private final ILoyaltyService loyaltyService;
    private final ISessionManager sessionManager;

    /**
     * ...
     * This Constructor sets the accountManagementService and loyaltyService to the objects created within the serviceContainer
     *
     * @param -              The service container object
     * @param sessionManager
     */
    public AccountManagementController(IAccountManagementService pAccountManagementService, ILoyaltyService pLoyaltyService, ISessionManager sessionManager) {
        this.accountManagementService = pAccountManagementService;
        this.loyaltyService = pLoyaltyService;
        this.sessionManager = sessionManager;
    }

    @FXML
    private Text loyaltyPoints;
    @FXML
    private Text userGreeting;


    /**
     * ...
     * This method sets the text value of userGreeting to include the name of the user stored in the Session Manager
     * This method gets the current loyalty points the user stored in the Session Manager and displays it to the user.
     *
     * @param event - JavaFX event
     */
    @FXML
    private void displayLoyaltyPoints(Event event) {


        String points = loyaltyService.retrieveLoyaltyPoints();

        userGreeting.setText("Hello, " + accountManagementService.getUsername());
        loyaltyPoints.setText(points + " Loyalty Points");
    }

    /**
     * ...
     * This method runs the logout method within the SessionManager and sets the view back to the welcome menu.
     */
    @FXML
    private void logout() {
        sessionManager.logout();
        App.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
    }

    /// Use account management service here
    private void deleteAccount() {
    ///accountManagementService.deleteAccount();
    }
}
