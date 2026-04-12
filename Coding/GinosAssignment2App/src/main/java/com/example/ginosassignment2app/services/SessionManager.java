package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.IUserController;

/**
 * This class is used to manage the current user.
 * It implements the ISessionManager interface. - Allows user getting and viewing used in mutliple serivces.
 * It also implements the IUserController interface. - Allows user setting used only in authenication service.
 */
public class SessionManager implements ISessionManager, IUserController {

    //Variable to hold the current user
    private IUser currentUser;

    public SessionManager()
    {}

    /**
     * Sets the current user
     * @param pCurrentUser - The user to be set as the current user
     */
    @Override
    public void updateUser(IUser pCurrentUser)
    {
        this.currentUser = new User(pCurrentUser);

    }

    /**
     * Gets the current user
     * @return - The current user
     */
    public IUser getCurrentUser()
    {
        return currentUser;
    }

    /**
     * Logs the user out
     */
    public void logout()
    {
        currentUser = null;

        //Force garbage collection
        //Without this, the user is still accessible in memory
        System.gc();
    }

}
