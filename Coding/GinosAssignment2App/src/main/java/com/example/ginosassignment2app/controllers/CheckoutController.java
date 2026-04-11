package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.PaymentResponse;
import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ICheckoutService;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.io.IOException;

/**
 * This class handles all interactions between the user and CheckoutView to services (buisness logic).
 */
public class CheckoutController {

    private final ICheckoutService checkoutService;
    private final ICartService cartService;
    private final SceneManager sceneManager = App.getSceneManager();


    @FXML
    private VBox mainVBox;
    @FXML
    private VBox cashConfirmVBox;
    @FXML
    private VBox cardTapVBox;
    @FXML
    private Label totalPriceLabel;
    @FXML
    private Label statusLabel;

    public CheckoutController(ICheckoutService checkoutService, ICartService cartService) {
        this.checkoutService = checkoutService;
        this.cartService = cartService;
    }

    @FXML
    public void initialize() {
        // Sysstem display total price for all items.
        double total = cartService.getTotal();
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
    private void handlePayWithCard() {
        // user select "Pay with Card/Contactless"
        mainVBox.setVisible(false);
        cardTapVBox.setVisible(true);
        // saaystema shows "Tap of Card" interface.
    }

    @FXML
    private void confirmCashPayment() {
        // User selects "Confirm Payment Method".
        PaymentResponse response = checkoutService.processCashPayment();
        statusLabel.setText(response.getMessage());

        if (!response.isSuccess()) {
            statusLabel.setStyle("-fx-text-fill: red;");
            // System returns back to home screen
            PauseTransition returnDelay = new PauseTransition(Duration.seconds(2));

            returnDelay.setOnFinished(e -> {
                try {
                    sceneManager.changeScene("/com/example/ginosassignment2app/FXML/welcome.fxml");
                } catch (IOException ex)
                {
                    ex.printStackTrace();
                }
            });
            returnDelay.play();
            return;
        }

        statusLabel.setStyle("-fx-text-fill: green;");
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(e -> {
            try {
                sceneManager.changeScene("/com/example/ginosassignment2app/FXML/customerHome.fxml");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        delay.play();
    }

    @FXML
    private void cancelPayment() {
        cashConfirmVBox.setVisible(false);
        if (cardTapVBox != null) {
            cardTapVBox.setVisible(false);
        }
        mainVBox.setVisible(true);
        statusLabel.setText("");
        statusLabel.setStyle("-fx-text-fill: red;");
    }

    @FXML
    private void simulateCardTap() {
        processCardPaymentTask(false);
    }

    @FXML
    private void simulateCardTimeout() {
        processCardPaymentTask(true);
    }

    private void processCardPaymentTask(boolean simulateTimeout) {
        // sytem will make a couple seconds of delay for a bank transaction simulating
        statusLabel.setText("Processing payment...");
        statusLabel.setStyle("-fx-text-fill: blue;");
        
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(e -> {
            PaymentResponse response = checkoutService.processCardPayment(simulateTimeout);
            statusLabel.setText(response.getMessage());
            
            if (!response.isSuccess()) {
                statusLabel.setStyle("-fx-text-fill: red;");
            } else {
                statusLabel.setStyle("-fx-text-fill: green;");
                
                // Returning to home screen
                PauseTransition returnDelay = new PauseTransition(Duration.seconds(2));
                returnDelay.setOnFinished(ev -> {
                    try {
                        sceneManager.changeScene("/com/example/ginosassignment2app/FXML/customerHome.fxml");
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });
                returnDelay.play();
            }
        });
        delay.play();
    }

    @FXML
    private void handleBack() {
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/cart.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
