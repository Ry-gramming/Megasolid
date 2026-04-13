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
 * This class handles cash payment processing (Use Case 4.1 - Payment by Cash).
 * Implements IPaymentService following the Strategy Pattern for separation of concerns.
 *
 * Basic Flow:
 * 1. Validates that a user is logged in.
 * 2. Creates a transaction record from the current cart.
 * 3. Logs the transaction to the Transaction Log Datastore.
 * 4. Marks the order as "Pending Cash Payment".
 *
 * Exception Flow:
 * E1.1. If the system cannot access the customer account, it returns a failure response
 *        with "My Account Temporarily Unavailable".
 */
public class CashPaymentService implements IPaymentService {

    private final ISessionManager sessionManager;
    private final ICartService cartService;
    private final ITransactionLogService transactionLogService;

    /**
     * Constructor for CashPaymentService.
     * @param sessionManager         - Provides access to the currently logged-in user
     * @param cartService            - Provides access to the customer's cart items and total
     * @param transactionLogService  - Handles logging transactions to the datastore
     */
    public CashPaymentService(ISessionManager sessionManager, ICartService cartService, ITransactionLogService transactionLogService) {
        this.sessionManager = sessionManager;
        this.cartService = cartService;
        this.transactionLogService = transactionLogService;
    }

    /**
     * Processes a cash payment.
     * Validates the user session, creates a transaction, logs it, and clears the cart.
     *
     * @return PaymentResponse with success=true and "Pending Cash Payment" on success,
     *         or success=false and "My Account Temporarily Unavailable" on failure.
     */
    @Override
    public PaymentResponse processPayment() {
        // Exception Flow E1.1 - System fails to access Customer Account
        if (sessionManager.getCurrentUser() == null) {
            return new PaymentResponse(false, "My Account Temporarily Unavailable");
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

        // Order is marked as "Pending Cash Payment"
        return new PaymentResponse(true, "Pending Cash Payment");
    }
}
