package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.PaymentResponse;

public interface ICheckoutService {
    PaymentResponse processCashPayment();
    PaymentResponse processCardPayment(boolean simulateTimeout);
}
