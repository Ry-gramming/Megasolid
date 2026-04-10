package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.models.PaymentResponse;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ICheckoutService;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;

import java.util.ArrayList;
import java.util.Date;

/***
 * This class is used to process checkouts.
 *
 */
public class CheckoutService implements ICheckoutService {
    ///  This class will contain logic for checkouts
    /// Class will be used by the CheckoutController

    private ISessionManager sessionManager;
    private ICartService cartService;
    private ITransactionLogService transactionLogService;
    private ILoyaltyService loyaltyService;

    /// YEHOR
    public CheckoutService(ISessionManager sessionManager, ICartService cartService, ITransactionLogService transactionLogService, ILoyaltyService loyaltyService) {
        this.sessionManager = sessionManager;
        this.cartService = cartService;
        this.transactionLogService = transactionLogService;
        this.loyaltyService = loyaltyService;
    }

    @Override
    public PaymentResponse processCashPayment() {
        if (sessionManager.getCurrentUser() == null) {
            return new PaymentResponse(false, "My Account Temporarily Unavailable");
        }

        double total = cartService.getTotal();
        Transaction t = new Transaction(
                sessionManager.getCurrentUser().getUsername(),
                new Date(),
                new ArrayList<>(cartService.getItems()),
                total);
        transactionLogService.logTransaction(t);
        
        double earned = loyaltyService.addLoyaltyPoints(total);
        String message = "Pending Cash Payment";
        if (earned > 0) {
            message += String.format(". You earned %.2f loyalty points!", earned);
        }
        
        cartService.clear();
        return new PaymentResponse(true, message);
    }

    @Override
    public PaymentResponse processCardPayment(boolean simulateTimeout) {
        if (sessionManager.getCurrentUser() == null) {
            return new PaymentResponse(false, "My Account Temporarily Unavailable");
        }

        if (simulateTimeout) {
            return new PaymentResponse(false, "Transaction Failed");
        }

        double total = cartService.getTotal();
        Transaction t = new Transaction(
                sessionManager.getCurrentUser().getUsername(),
                new Date(),
                new ArrayList<>(cartService.getItems()),
                total);
        transactionLogService.logTransaction(t);

        double earned = loyaltyService.addLoyaltyPoints(total);
        String message = "Payment Successful";
        if (earned > 0) {
            message += String.format(". You earned %.2f loyalty points!", earned);
        }

        cartService.clear();
        return new PaymentResponse(true, message);
    }
}
