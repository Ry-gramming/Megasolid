package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;

import java.io.File;
import java.util.List;

/***
 * This class contains logic for loyalty points retrieval and updating.
 */
public class LoyaltyService implements ILoyaltyService {

    private ISessionManager sessionManager;
    private final IFileReader fileReader;
    private final IFileWriter fileWriter;
    private final File usersFile = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Users.JSON");

    /**
     * This constructor retrieves the sessionManager from the service container and assigns it to the controller variable.
     * @param pSessionManager - The ISessionManager object from the service container
     * @param fileReader - The IFileReader object from the service container
     * @param fileWriter - The IFileWriter object from the service container
     */
    public LoyaltyService(ISessionManager pSessionManager, IFileReader fileReader, IFileWriter fileWriter){
        this.sessionManager = pSessionManager;
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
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
            List<User> users = fileReader.convertCurrentFile(User.class, usersFile);
            for (User u : users) {
                if (u.getUsername().equals(user.getUsername())) {
                    u.setLoyaltyPoints(user.getLoyaltyPoints());
                    break;
                }
            }
            fileWriter.writeValueToJSON(users, usersFile);
        } catch (Exception e) {
            System.out.println("Error saving loyalty points to database: " + e.getMessage());
        }

        return earnedPoints;
    }
}
