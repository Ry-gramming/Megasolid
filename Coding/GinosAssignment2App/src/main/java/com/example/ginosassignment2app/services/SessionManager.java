package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

public class SessionManager implements ISessionManager {

    private IUser currentUser;

    public SessionManager()
    {

    }

    public void setCurrentUser(IUser pCurrentUser)
    {
        this.currentUser = pCurrentUser;

    }

    public IUser getCurrentUser()
    {

        return currentUser;
    }

    public void logout()
    {
        currentUser = null;
    }
}
