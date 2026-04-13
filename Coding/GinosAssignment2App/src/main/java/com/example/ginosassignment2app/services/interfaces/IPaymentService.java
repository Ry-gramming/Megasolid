package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.PaymentResponse;



public interface IPaymentService {
    /**
     
     * @return PaymentResponse containing the result and a user-facing message.
     */
    PaymentResponse processPayment();
}
