package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

/***...
 * This class contains logic for loyalty points retrieval and updating.
 */
public class LoyaltyService implements ILoyaltyService {

    private ISessionManager sessionManager;

    /**...
     * This constructor retrieves the sessionManager from the service container and assigns it to the controller variable.
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public LoyaltyService(ISessionManager pSessionManager){
        this.sessionManager = pSessionManager;
    }

    /***...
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
}
