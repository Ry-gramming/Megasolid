package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

public class CheckoutController {

    private final ISessionManager sessionManager;
    public CheckoutController(ServiceContainer serviceContainer, ISessionManager pSessionManager) {
        /// YEHOR
        this.sessionManager = pSessionManager;
    }
    //HANDLES UPDATING AND DISPLAYING Checkout VIEW
    //This class will be used to send the userinput to the ICheckoutService Later
}
