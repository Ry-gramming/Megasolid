package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.StyleManager;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Slider;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.scene.control.Label;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

import java.io.IOException;

/**
 * This Class Handles interactions between the user and AccountManagementView to services (business logic).
 */
public class AccountManagementController {


    /// Variables created to store reference to the services from the service container.
    /// Variables are final to prevent value changes
    private final IAccountManagementService accountManagementService;
    private final ILoyaltyService loyaltyService;
    private final ISessionManager sessionManager;
    private final SceneManager sceneManager = App.getSceneManager();
    private final StyleManager styleManager = sceneManager.getStyleManager();

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pAccountManagementService - The IAccountManagementService object from the service container
     * @param pLoyaltyService - The ILoyaltyService object from the service container
     * @param sessionManager - The ISessionManager object from the service container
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
    @FXML
    private Label statusLabel;


    /**
     * ...
     * This method sets the text value of userGreeting to include the name of the user stored in the Session Manager
     * This method gets the current loyalty points the user stored in the Session Manager and displays it to the user.
     *
     * @param event - JavaFX event */
    @FXML
    private Text loyaltyPointsTitle;
    @FXML
    private Slider fontSlider;
    @FXML
    private BorderPane root;
    @FXML
    private MenuBarController toolBarController;

    @FXML
    private void initialize() {
        fontSlider.setMin(16);
        fontSlider.setMax(32);
        fontSlider.setBlockIncrement(8);
        fontSlider.setValue(styleManager.getFontSize());

        /// https://www.geeksforgeeks.org/java/javafx-slider-class/
        fontSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observable,Number oldValue, Number newValue)
            {
                styleManager.changeFontSize(newValue.intValue());
            }
        });
    }


    /**
     * This method retrieves the loyalty points of the current user from the loyalty service.
     * If the user is not logged in or the user is not a customer, an error message is displayed.
     * @param event - JavaFX Event
     */
    @FXML
    private void displayLoyaltyPoints(Event event) {

        try {
            String points = loyaltyService.retrieveLoyaltyPoints(); //Calls the retrieveLoyaltPoints method and stores the results in variable.

            //If no error is thrown, the view text is updated.
            userGreeting.setText("Hello, " + accountManagementService.getUsername());
            loyaltyPoints.setText(points + " Loyalty Points");
        }

        //If an error is thrown, the view text is updated with an error message.
        catch (IllegalArgumentException e)
        {
            userGreeting.setText("");
            loyaltyPoints.setText(e.getMessage());
            loyaltyPointsTitle.setText("Error");
        }
    }

    /**
     *
     * This method runs the logout method within the SessionManager and sets the view back to the welcome menu.
     */
    @FXML
    private void logout() {
        sessionManager.logout();
        try
        {
            sceneManager.changeScene(GlobalValues.WELCOME_FXML);
        }
        catch (IOException e) {
            e.printStackTrace();
            statusLabel.setText("Error changing scene");
        }
    }

    @FXML
    private void deleteAccount() {

        boolean success = accountManagementService.deleteAccount();

        if (success) {
            statusLabel.setText("Account deleted");

            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(e -> {
                try {
                    sceneManager.changeScene(GlobalValues.WELCOME_FXML);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });

            pause.play();

        } else {
            statusLabel.setText("Error deleting account");
        }
    }
}