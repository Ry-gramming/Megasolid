package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.Encryptor;
import com.example.ginosassignment2app.utils.IUserRepo;


public class AccountManagementService implements IAccountManagementService {
    ///  This class will contain logic for account management
    /// Class will be used by the AccountManagementController


    private final ISessionManager sessionManager;
    private final IUserRepo userRepository;

    /**
     * The constructor for the account management service
     *
     * @param pSessionManager - The session manager object from the service container
     */
    public AccountManagementService(ISessionManager pSessionManager, IUserRepo userRepositiory) {
        this.sessionManager = pSessionManager;
        this.userRepository = userRepositiory;
    }

    /**
     * Getter for the currently logged in user's username
     *
     * @return - Returns the username of the currently logged in user
     */
    public String getUsername() {
        System.out.println(sessionManager);
        return sessionManager.getCurrentUser().getUsername();
    }
    /// KORBEN AND CALLUM (Account Deletion) (Password Changing)
    /// Password deletion/Change confirmation
    /// regular expression for password requirement (ask Korben)

    /// Change of password using string
    @Override
    public boolean changePassword(String oldPassword, String newPassword) {
        IUser currentUser = sessionManager.getCurrentUser();
        if (currentUser == null) {
            System.out.println("No user logged in");
            return false;
        }

        try {
            String username = sessionManager.getCurrentUser().getUsername();

            IUser user = userRepository.getUser(username);

            if (user == null) return false;

            if (!Encryptor.verifyPassword(oldPassword, user.getPassword())) {
                System.out.println("Incorrect old password");
                return false;
            }
            String hashedNewPassword = Encryptor.hashPassword(newPassword);

            user.setPassword(hashedNewPassword);

            userRepository.update(user);

            System.out.println("Password changed successfully");
            return true;

        } catch (Exception e) {
            System.out.println("Error changing password: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /// Delete Account
    @Override
    public boolean deleteAccount() {
        IUser currentUser = sessionManager.getCurrentUser();

        if (currentUser == null) {
            System.out.println("No user logged in");
            return false;
        }

        // changes IUser to user (may need changing)
        User userToDelete = userRepository.getUser(currentUser.getUsername());

        // remove user
        userRepository.delete(userToDelete);

        // Save changes
        sessionManager.logout();

        System.out.println("Account deleted successfully");

        return true;

    }

}