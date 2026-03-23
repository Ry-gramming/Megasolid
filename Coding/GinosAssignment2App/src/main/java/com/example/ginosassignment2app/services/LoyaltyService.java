package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.SessionManager;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;

public class LoyaltyService implements ILoyaltyService {

    /***...
     * This method returns loyalty points value of the user.
     * @param user - The IUser object to get loyaltyPoints off
     * @return - Returns invalid customer, no user logged in or the Loyaltypoints held by the customer.
     */
    public String retrieveLoyaltyPoints(IUser user){

        if (user == null){
            return "No User Logged in";
        }
        /// If the logged-in user is a customer return the loyalty points held
        if (user.getAccessLevel() == AccessLevel.CUSTOMER) {
            return String.valueOf(user.getLoyaltyPoints());
        }
        return "User is not a valid customer";
    }
}
