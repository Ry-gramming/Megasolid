package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.example.ginosassignment2app.utils.UserRepositiory;

import java.io.File;
import java.util.List;

/***
 * This class contains logic for loyalty points retrieval and updating.
 */
public class LoyaltyService implements ILoyaltyService {

    private final ISessionManager sessionManager;
    private final UserRepositiory userRepositiory;



    public LoyaltyService(ISessionManager sessionController, UserRepositiory userRepositiory) {
        this.sessionManager = sessionController;
        this.userRepositiory = userRepositiory;

    }

    /***
     * This method retrieves the loyalty points of the currently logged in user.
     * @return - The loyalty points of the currently logged in user
     * @throws IllegalArgumentException - exception thrown if no user is logged in or the user is not a customer
     */
    @Override
    public String retrieveLoyaltyPoints() throws IllegalArgumentException {

        IUser user = sessionManager.getCurrentUser();

        if (user == null || user.getAccessLevel() != AccessLevel.CUSTOMER) {

            throw new IllegalArgumentException("No user logged in");
        }
        /// If the logged-in user is a customer return the loyalty points held
        return String.valueOf(user.getLoyaltyPoints());
    }

    /***
     * This method calculate LOYALTY points and add them yo the current user's banance
     * @param costGBP - total traansaction cost
     * @return - number of loyalty points which user earned
     */
    @Override
    public double addLoyaltyPoints(double costGBP) {
        IUser user = sessionManager.getCurrentUser();

       
        //if user is not aautorizes a scustomer , points will be not added 
        if (user == null || user.getAccessLevel() != AccessLevel.CUSTOMER) {
            return 0f;
        }

        float EARN_RATE = 1.0f; // 1 point per £1

        double earnedPoints = costGBP * EARN_RATE;
        
        user.setLoyaltyPoints(user.getLoyaltyPoints() + earnedPoints);
        System.out.println("User earned " + earnedPoints + " points");
        
        try {
            IUser editUser = userRepositiory.getUser(user.getUsername());
            editUser.setLoyaltyPoints(user.getLoyaltyPoints());
            userRepositiory.updateUser();

        } catch (Exception e) {
            System.out.println("Error saving loyalty points to database: " + e.getMessage());
        }

        return earnedPoints;
    }
}
