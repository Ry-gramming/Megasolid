package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.SessionManager;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;

public class LoyaltyService implements ILoyaltyService {


    public String retrieveLoyaltyPoints(IUser user){

        if (user == null){
            return "No User Logged in";
        }
        if (user.getAccessLevel() == AccessLevel.CUSTOMER) {
            return String.valueOf(user.getLoyaltyPoints());
        }
        return "User is not a valid customer";
    }
}
