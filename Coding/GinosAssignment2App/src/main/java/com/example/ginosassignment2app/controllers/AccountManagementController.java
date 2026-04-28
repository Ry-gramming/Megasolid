package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.StyleManager;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Slider;
import javafx.scene.text.Text;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;

/**
 * This Class Handles interactions between the user and AccountManagementView to services (business logic).
 *
 * Resources Used
 * GeeksForGeeks (2022) https://www.geeksforgeeks.org/java/javafx-slider-class/
 */
public class AccountManagementController {


    /// Variables created to store reference to the services from the service container.
    /// Variables are final to prevent value changes
    private final IAccountManagementService accountManagementService;
    private final ILoyaltyService loyaltyService;
    private final ISessionManager sessionManager;
    private final ICartService cartService;
    private final SceneManager sceneManager = App.getSceneManager();
    private final StyleManager styleManager = sceneManager.getStyleManager();

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pAccountManagementService - The IAccountManagementService object from the service container
     * @param pLoyaltyService - The ILoyaltyService object from the service container
     * @param sessionManager - The ISessionManager object from the service container
     */
    public AccountManagementController(IAccountManagementService pAccountManagementService, ILoyaltyService pLoyaltyService, ISessionManager sessionManager, ICartService pCartService) {
        this.accountManagementService = pAccountManagementService;
        this.loyaltyService = pLoyaltyService;
        this.sessionManager = sessionManager;
        this.cartService = pCartService;
    }

    /**
     * Used to display the user's loyalty points.
     */
    @FXML
    private Text loyaltyPoints;
    /**
     * Used to display a greeting with user's username.
     */
    @FXML
    private Text userGreeting;
    /**
     * Slider used to change the font size of the text.
     */
    @FXML
    private Slider fontSlider;

    /// Input field for the user's current password
    @FXML
    private PasswordField oldPasswordField;

    /// Input field for entering the new password
    @FXML
    private PasswordField newPasswordField;

    /// Input field to confirm the new password
    @FXML
    private PasswordField confirmPasswordField;

    /// Label used to display password change status messages (success/error)
    @FXML
    private Label passwordStatusLabel;

    /// Label used to display Account deletion (success/error)
    @FXML
    private Label deleteStatusLabel;

    /// Input field for entering password to deleted account
    @FXML
    private PasswordField deletePasswordField;

    /// Input field for entering password confirmation to deleted account
    @FXML
    private PasswordField deleteConfirmPasswordField;

    /**
     * This method initializes the slider and sets the initial value to the current font size.
     * It also adds a listener to the slider to update the font size when the value changes.
     */
    @FXML
    private void initialize() {
        fontSlider.setMin(16);
        fontSlider.setMax(32);
        fontSlider.setBlockIncrement(8);
        fontSlider.setValue(styleManager.getFontSize());

        /// GeeksForGeeks (2022)  https://www.geeksforgeeks.org/java/javafx-slider-class/
        /// TifaLAB School (2016) https://www.youtube.com/watch?v=_vowwSOFRyg

        /// Adds an event listener to font slider
        fontSlider.valueProperty().addListener(new ChangeListener<Number>() {
            /**
             * This method is called when the value of the slider changes.
             * It updates the font size of the root node.
             * 16 is the minimum font size, 32 is the maximum font size.
             * The value of the slider is converted to an integer.
             * @param observable - The value of the slider
             * @param oldValue - The previous value of the slider
             * @param newValue - The new value of the slider
             */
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

        if(sessionManager.getCurrentUser() == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No User Logged In");
            alert.setContentText("Returning to Welcome Screen.");
            alert.setOnCloseRequest(e -> sceneManager.changeScene(GlobalValues.WELCOME_FXML));
            alert.showAndWait();
            return;
        }
        try {
            String format = "Hello, %s";
            String format2 = "%s Loyalty Points";
            String points = String.format(format2,loyaltyService.retrieveLoyaltyPoints()); //Calls the retrieveLoyaltPoints method and stores the results in variable.
            String greeting = String.format(format,accountManagementService.getUsername());
            //If no error is thrown, the view text is updated.
            userGreeting.setText(greeting);
            loyaltyPoints.setText(points);
        }

        //If an error is thrown, the view text is updated with an error message.
        catch (IllegalArgumentException e)
        {
            loyaltyPoints.setText("Unable to retrieve loyalty points.");
        }
    }

    /**
     *
     * This method runs the logout method within the SessionManager and sets the view back to the welcome menu.
     */
    @FXML
    private void logout() {
        cartService.clear(); //clear the cart on logout
        sessionManager.logout();
        sceneManager.changeScene(GlobalValues.WELCOME_FXML);
    }

    /// Use account management service here
    @FXML
    private void deleteAccount() {

        String password = deletePasswordField.getText();
        String confirmPassword = deleteConfirmPasswordField.getText();

        if (password.isEmpty() || confirmPassword.isEmpty()) {
            deleteStatusLabel.setText("Please fill in both password fields");
            return;
        }

        if (!password.equals(confirmPassword)) {
            deleteStatusLabel.setText("Passwords do not match");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Account");
        alert.setHeaderText("Are you sure?");
        alert.setContentText("This action cannot be undone.");

        alert.showAndWait().ifPresent(response -> {
            if (response.getText().equals("OK")) {

                boolean success = accountManagementService.deleteAccount(password);

                if (success) {
                    cartService.clear();
                    sceneManager.changeScene(GlobalValues.WELCOME_FXML);
                } else {
                    deleteStatusLabel.setText("Failed to delete account.");
                }
            }
        });
    }

    /**
     * Handles password change form submission.
     * retrieves input from UI fields
     * validates inputs are not empty
     * ensures new password matches confirmation
     * calls service layer to update password
     */
    @FXML
    private void handleChangePassword() {

        if (sessionManager.getCurrentUser() == null) {
            passwordStatusLabel.setText("No user logged in");
            return;
        }

        // Retrieve user input from password fields
        String oldPass = oldPasswordField.getText();
        String newPass = newPasswordField.getText();
        String confirmPass = confirmPasswordField.getText();

        // Check that no fields are empty
        if (oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            passwordStatusLabel.setText("All fields are required");
            return;
        }

        // makes sure new password matches
        if (!newPass.equals(confirmPass)) {
            passwordStatusLabel.setText("New passwords do not match");
            return;
        }

        // Call service layer to attempt password change
        boolean success = accountManagementService.changePassword(oldPass, newPass);

        if (success) {
            // Display success message and clear input fields
            passwordStatusLabel.setText("Password changed successfully");
            oldPasswordField.clear();
            newPasswordField.clear();
            confirmPasswordField.clear();
        } else {
            // Display error message if password change fails
            passwordStatusLabel.setText("Password change failed");
            }
        }
    }
