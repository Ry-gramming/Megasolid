package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.PaymentResponse;
import com.example.ginosassignment2app.services.interfaces.ICheckoutService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.services.interfaces.IPaymentService;



public class CheckoutService implements ICheckoutService {
    ///  This class will contain logic for checkouts
    /// Class will be used by the CheckoutController

    private final IPaymentService cashPaymentService;
    private final CardPaymentService cardPaymentService;

    /**
     * Constructor for CheckoutService.
     * @param cashPaymentService - The cash payment strategy (IPaymentService)
     * @param cardPaymentService - The card payment strategy (CardPaymentService)
     */
    public CheckoutService(IPaymentService cashPaymentService, CardPaymentService cardPaymentService) {
        this.cashPaymentService = cashPaymentService;
        this.cardPaymentService = cardPaymentService;
    }

    /**
     * Processes a cash payment by delegating to the CashPaymentService.
     * @return PaymentResponse indicating success or failure
     */
    @Override
    public PaymentResponse processCashPayment() {
        return cashPaymentService.processPayment();
    }

    /**
     * Processes a card/contactless payment by delegating to the CardPaymentService.
     * Sets the timeout simulation flag before processing.
     * @param simulateTimeout - true to simulate a connection timeout (exception flow)
     * @return PaymentResponse indicating success or failure
     */
    @Override
    public PaymentResponse processCardPayment(boolean simulateTimeout) {
        cardPaymentService.setSimulateTimeout(simulateTimeout);
        return cardPaymentService.processPayment();
    }
}
