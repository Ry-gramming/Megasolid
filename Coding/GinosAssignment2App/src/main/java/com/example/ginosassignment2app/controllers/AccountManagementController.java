package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.SessionManager;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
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

    /**...
     * This Constructor sets the accountManagementService and loyaltyService to the objects created within the serviceContainer
     * @param serviceContainer - The service container object
     */
    public AccountManagementController(IAccountManagementService pAccountManagementService, ILoyaltyService pLoyaltyService) {
        this.accountManagementService = pAccountManagementService;
        this.loyaltyService = pLoyaltyService;
    }

    @FXML
    private Text loyaltyPoints;
    @FXML
    private Text userGreeting;


    /**...
     * This method sets the text value of userGreeting to include the name of the user stored in the Session Manager
     * This method gets the current loyalty points the user stored in the Session Manager and displays it to the user.
     * @param event - JavaFX event
     */
    @FXML
    private void getLoyaltyPoints(Event event){
        IUser user = SessionManager.INSTANCE.getCurrentUser();

        String points = loyaltyService.retrieveLoyaltyPoints(user);

        userGreeting.setText("Hello, " + user.getUsername() );
        loyaltyPoints.setText(points + " Loyalty Points");
    }

    /**...
     * This method runs the logout method within the SessionManager and sets the view back to the welcome menu.
     */
    @FXML
    private void logout(){
        SessionManager.INSTANCE.logout();
        App.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
    }
}
