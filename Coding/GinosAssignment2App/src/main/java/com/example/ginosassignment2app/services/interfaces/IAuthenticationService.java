package com.example.ginosassignment2app.services.interfaces;

/**
 * This interface is used to define the methods that the authentication services must implement.
 */
public interface IAuthenticationService {
    /**
     * This method authenticates the user and returns true if successful, false otherwise.
     * @param username - The username of the user
     * @param password - The password of the user
     * @return boolean - True if the user is authenticated, false otherwise
     */
    boolean login(String username, String password);

}
