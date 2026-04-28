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

    /**
     * Changes the password of the currently logged-in user.
     * checks user is logged in
     * verifies old password
     * hashes and stores the new password
     * updates the user in the repository
     */
    @Override
    public boolean changePassword(String oldPassword, String newPassword) {

        // Gets the currently logged-in user from the session
        IUser currentUser = sessionManager.getCurrentUser();
        if (currentUser == null) {
            System.out.println("No user logged in");
            return false;
        }

        try {
            // Get username and fetch logged-in user from repository
            String username = sessionManager.getCurrentUser().getUsername();
            IUser user = userRepository.getUser(username);

            if (user == null) return false;

            // Verify the old password matches the stored hashed password
            if (!Encryptor.verifyPassword(oldPassword, user.getPassword())) {
                System.out.println("Incorrect old password");
                return false;
            }

            // Hash the new password before storing it
            String hashedNewPassword = Encryptor.hashPassword(newPassword);
            user.setPassword(hashedNewPassword);

            // Update the user in persistent storage
            userRepository.update(user);

            System.out.println("Password changed successfully");
            return true;

        } catch (Exception e) {
            // Handle unexpected errors during password change
            System.out.println("Error changing password: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /// Delete Account
    @Override
    public boolean deleteAccount(String password) {
        try {
            IUser currentUser = sessionManager.getCurrentUser();

            if (currentUser == null) {
                System.out.println("No user logged in");
                return false;
            }

            User user = userRepository.getUser(currentUser.getUsername());

            if (user == null) {
                System.out.println("User not found");
                return false;
            }

            if (!Encryptor.verifyPassword(password, user.getPassword())) {
                System.out.println("Incorrect password");
                return false;
            }
            boolean deleted = userRepository.delete(user);

            if (!deleted) {
                System.out.println("Delete failed");
                return false;
            }

            sessionManager.logout();

            System.out.println("Account deleted successfully");
            return true;

        } catch (Exception e) {
            System.out.println("Error deleting account: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}