package com.example.ginosassignment2app.services.interfaces;



/**
 * This interface is used to define the methods that the loyalty service must implement.
 */
public interface ILoyaltyService {
    /**
     * This method retrieves the loyalty points from the user's account.
     * @return String - The loyalty points of the user.
     */
    String retrieveLoyaltyPoints();
    double awardPointsFromLastTransaction();
}
