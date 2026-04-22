package com.example.ginosassignment2app.services.interfaces;

/**
 * This interface is used to define the methods that the AccountManagementServices must implement.
 *
 */
public interface IAccountManagementService {
    /**
     * This method returns the username of the user
     * @return String - The username of the user
     */
    String getUsername();
    boolean deleteAccount();
    boolean changePassword(String oldPassword, String newPassword);
}

