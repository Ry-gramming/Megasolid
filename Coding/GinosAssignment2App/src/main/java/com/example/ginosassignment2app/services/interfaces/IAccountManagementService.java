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
    boolean deleteAccount(String password);

    /**
     * Changes the password of the currently logged-in user.
     * oldPassword the user's current password (verification)
     * newPassword the new password that will be changed
     * return true if the password was successfully changed, false otherwise
     */
    boolean changePassword(String oldPassword, String newPassword);
}

