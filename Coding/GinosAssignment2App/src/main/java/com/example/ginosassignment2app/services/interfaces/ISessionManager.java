package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.IUser;

public interface ISessionManager {

    public void setCurrentUser(IUser currentUser);

    public IUser getCurrentUser();

    public void logout();
}
