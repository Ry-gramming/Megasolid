package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Date;

public class CheckoutController {

    private final ISessionManager sessionManager;
    private final ICartService cartService;
    private final ITransactionLogService transactionLogService;

    @FXML
    private VBox mainVBox;
    @FXML
    private VBox cashConfirmVBox;
    @FXML
    private Label totalPriceLabel;
    @FXML
    private Label statusLabel;

    public CheckoutController(ServiceContainer serviceContainer, ISessionManager pSessionManager) {
        // #!# Added dependencies from ServiceContainer to handle cart and transactions
        this.sessionManager = pSessionManager;
        this.cartService = serviceContainer.getCartService();
        this.transactionLogService = serviceContainer.getTransactionLogService();
    }

    @FXML
    public void initialize() {
        // Sysstem display total price for all items.
        float total = cartService.getTotal();
        totalPriceLabel.setText(String.format("Total: £%.2f", total));
    }

    @FXML
    private void handlePayWithCash() {
        // user selects "Pay with Cashh" as payment method.
        mainVBox.setVisible(false);
        cashConfirmVBox.setVisible(true);
        // System ask user to confirm that they will pay at the counter
    }

    @FXML
    private void confirmCashPayment() {
        // User selects "Confirm Payment Method".
        if (sessionManager.getCurrentUser() == null) {
            // System fails to access Customer Account Datastore
            System.err.println("Error: Could not access customer account.");
            // System displays "My Account Temporarily Unavailable" to the customer.
            statusLabel.setText("My Account Temporarily Unavailable");
            statusLabel.setStyle("-fx-text-fill: red;");

            // System returns back to home screen
            PauseTransition returnDelay = new PauseTransition(Duration.seconds(2));
            returnDelay.setOnFinished(e -> App.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml"));
            returnDelay.play();
            return;
        }

        // system marks the order as a "Pending Cash Payment"
        statusLabel.setText("Pending Cash Payment");
        statusLabel.setStyle("-fx-text-fill: green;");

        // System generates id and update Transaction Log.
        Transaction t = new Transaction(
                sessionManager.getCurrentUser().getUsername(),
                new Date(),
                new ArrayList<>(cartService.getItems()),
                cartService.getTotal());
        transactionLogService.logTransaction(t);

        // Customer order is recorded, and the system prepares to track loyalty points.
        cartService.clear();

        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(e -> App.changeScene("/com/example/ginosassignment2app/FXML/customerHome.fxml"));
        delay.play();
    }

    @FXML
    private void cancelPayment() {
        cashConfirmVBox.setVisible(false);
        mainVBox.setVisible(true);
        statusLabel.setText("");
    }

    @FXML
    private void handleBack() {
        App.changeScene("/com/example/ginosassignment2app/FXML/cart.fxml");
    }
}
