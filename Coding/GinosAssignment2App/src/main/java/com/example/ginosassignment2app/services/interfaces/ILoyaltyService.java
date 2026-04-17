package com.example.ginosassignment2app.services.interfaces;



/**
 * This interface is used to define the methods that the loyalty service must implement.
 */
public interface ILoyaltyService {
    String retrieveLoyaltyPoints();
    double awardPointsFromLastTransaction();
}
