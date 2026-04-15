package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.Encryptor;

public class AccountManagementService implements IAccountManagementService {
    ///  This class will contain logic for account management
    /// Class will be used by the AccountManagementController


    private ISessionManager sessionManager;

    /**
     * The constructor for the account management service
     * @param pSessionManager - The session manager object from the service container
     */
    public AccountManagementService (ISessionManager pSessionManager)
    {
        this.sessionManager = pSessionManager;
    }

    /**
     * Getter for the currently logged in user's username
     * @return - Returns the username of the currently logged in user
     */
    public String getUsername(){
        System.out.println(sessionManager);
        return sessionManager.getCurrentUser().getUsername();
    }
    /// KORBEN AND CALLUM (Account Deletion) (Password Changing)
    /// Password deletion/Change confirmation
    /// regular expression for password requirement (ask Korben)

    /// Change of password using string
    public boolean changePassword(String newPassword, String confirmPassword) {
        /// checking that the fields are both filled
        if (newPassword == null || confirmPassword == null || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            System.out.println("Please fill in all fields");
            return false;
        }
        /// Check that the password matches
        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Passwords do not match");
            return false;
        }


        sessionManager.getCurrentUser().setPassword(newPassword);

        System.out.println("Password changed successfully");
        return true;
    }
    /// Delete Account
    @Override
    public boolean deleteAccount() {

        if (sessionManager.getCurrentUser() == null) {
            System.out.println("No user logged in");
            return false;
        }

        System.out.println("Account deleted successfully");

        sessionManager.logout();

        return true;
    }

}