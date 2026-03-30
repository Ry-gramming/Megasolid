package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

public class LoyaltyService implements ILoyaltyService {

    private ISessionManager sessionManager;

    /***...
     * This method returns loyalty points value of the user.
     * @param user - The IUser object to get loyaltyPoints off
     * @return - Returns invalid customer, no user logged in or the Loyaltypoints held by the customer.
     */
    public LoyaltyService(ISessionManager pSessionManager){
        this.sessionManager = pSessionManager;
    }

    public String retrieveLoyaltyPoints(){

        IUser user = sessionManager.getCurrentUser();
        if (user == null){
            return "No User Logged in";
        }
        /// If the logged-in user is a customer return the loyalty points held
        if (user.getAccessLevel() == AccessLevel.CUSTOMER) {
            System.out.println(sessionManager);
            return String.valueOf(user.getLoyaltyPoints());
        }
        return "User is not a valid customer";
    }
}
