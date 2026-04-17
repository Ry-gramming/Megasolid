package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.PaymentResponse;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.IPaymentService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class handles card/contactless payment processing (Use Case 4.2 - Payment by Card/Contactless).
 * Implements IPaymentService following the Strategy Pattern for separation of concerns.
 *
 * Basic Flow:
 * 1. Validates that a user is logged in.
 * 2. Checks for a simulated connection timeout.
 * 3. Creates a transaction record from the current cart.
 * 4. Logs the transaction to the Transaction Log Datastore.
 * 5. Returns "Payment Successful".
 *
 * Exception Flow:
 * E1.1. Simulated connection timeout — returns "Transaction Failed".
 */
public class CardPaymentService implements IPaymentService {

    private final ISessionManager sessionManager;
    private final ICartService cartService;
    private final ITransactionLogService transactionLogService;

    /// Flag to simulate a connection timeout for exception flow testing
    private boolean simulateTimeout;

    /**
     * Constructor for CardPaymentService.
     * @param sessionManager         - Provides access to the currently logged-in user
     * @param cartService            - Provides access to the customer's cart items and total
     * @param transactionLogService  - Handles logging transactions to the datastore
     */
    public CardPaymentService(ISessionManager sessionManager, ICartService cartService, ITransactionLogService transactionLogService) {
        this.sessionManager = sessionManager;
        this.cartService = cartService;
        this.transactionLogService = transactionLogService;
        this.simulateTimeout = false;
    }

    /**
     * Sets whether the next payment should simulate a connection timeout.
     * This is used to demonstrate the exception flow (E1.1).
     * @param simulateTimeout - true to simulate a timeout, false for normal processing
     */
    public void setSimulateTimeout(boolean simulateTimeout) {
        this.simulateTimeout = simulateTimeout;
    }

    /**
     * Processes a card/contactless payment.
     * Validates the user session, checks for simulated timeout, creates a transaction,
     * logs it, and clears the cart.
     *
     * @return PaymentResponse with success=true and "Payment Successful" on success,
     *         success=false and "Transaction Failed" on simulated timeout,
     *         or success=false and "My Account Temporarily Unavailable" if session is invalid.
     */
    @Override
    public PaymentResponse processPayment() {
        // Validate user session
        if (sessionManager.getCurrentUser() == null) {
            return new PaymentResponse(false, "My Account Temporarily Unavailable");
        }

        // Exception Flow E1.1 - Simulated Connection Timeout
        if (simulateTimeout) {
            return new PaymentResponse(false, "Transaction Failed");
        }

        // Create a new transaction from the current cart
        Transaction transaction = new Transaction(
                sessionManager.getCurrentUser().getUsername(),
                new Date(),
                new ArrayList<>(cartService.getItems()),
                cartService.getTotal()
        );

        // Log the transaction to the Transaction Log Datastore
        transactionLogService.logTransaction(transaction);

        // Clear the cart after successful payment
        cartService.clear();

        // Payment is successful
        return new PaymentResponse(true, "Payment Successful");
    }
}
