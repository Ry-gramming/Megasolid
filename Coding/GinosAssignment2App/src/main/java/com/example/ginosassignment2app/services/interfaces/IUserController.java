package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.IUser;

/**
 * This interface is used to define the methods that the sessonManager must implement for setting the current user.
 */
public interface IUserController {
    /**
     * This method updates the current user.
     * @param user - The user to be updated.
     */
    void updateUser(IUser user);
}
