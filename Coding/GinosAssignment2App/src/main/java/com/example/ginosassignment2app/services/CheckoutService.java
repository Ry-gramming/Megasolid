package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.ICheckoutService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;

import java.util.ArrayList;
import java.util.Date;

/***...
 * This class is used to process checkouts.
 *
 */
public class CheckoutService implements ICheckoutService {
    ///  This class will contain logic for checkouts
    /// Class will be used by the CheckoutController

    private ISessionManager sessionManager;
    private ICartService cartService;
    private ITransactionLogService transactionLogService;

    /// YEHOR
    public CheckoutService(ISessionManager sessionManager, ICartService cartService, ITransactionLogService transactionLogService) {
        this.sessionManager = sessionManager;
        this.cartService = cartService;
        this.transactionLogService = transactionLogService;
    }

    @Override
    public boolean processCashPayment() {
        if (sessionManager.getCurrentUser() == null) {
            return false;
        }

        Transaction t = new Transaction(
                sessionManager.getCurrentUser().getUsername(),
                new Date(),
                new ArrayList<>(cartService.getItems()),
                cartService.getTotal());
        transactionLogService.logTransaction(t);
        cartService.clear();
        return true;
    }
}
