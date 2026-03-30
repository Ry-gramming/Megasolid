package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.services.interfaces.ICheckoutService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

public class CheckoutService implements ICheckoutService {
    ///  This class will contain logic for checkouts
    /// Class will be used by the CheckoutController

    private ISessionManager sessionManager;
    /// YEHOR
    public CheckoutService (ISessionManager  sessionManager){

    }
}
