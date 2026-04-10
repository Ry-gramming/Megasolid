package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.services.interfaces.IPaymentService;

public class CashPaymentService implements IPaymentService {


    @Override
    public String processPayment() {
        return "Cash Payment Successful";
    }
}
