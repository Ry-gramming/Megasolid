package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.PaymentResponse;

/***
 * This interface is used to define the methods that the checkout service must implement.

 */
public interface ICheckoutService {
    PaymentResponse processCashPayment();
    PaymentResponse processCardPayment(boolean simulateTimeout);
}
