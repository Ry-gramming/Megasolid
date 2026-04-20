package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.Encryptor;
import com.example.ginosassignment2app.utils.IUserRepo;
import com.example.ginosassignment2app.utils.UserRepositiory;

public class AccountManagementService implements IAccountManagementService {
    ///  This class will contain logic for account management
    /// Class will be used by the AccountManagementController


    private ISessionManager sessionManager;
    private final IUserRepo userRepository;
    /**
     * The constructor for the account management service
     * @param pSessionManager - The session manager object from the service container
     */
    public AccountManagementService(ISessionManager pSessionManager, IUserRepo userRepositiory)
    {
        this.sessionManager = pSessionManager;
        this.userRepository = userRepositiory;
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
    public boolean changePassword(String newPassword, String oldPassword) { // 1 usage
        /// checking that the fields are both filled

        try {
            String loginUser = sessionManager.getCurrentUser().getUsername();

            IUser user = userRepository.getUser(loginUser);
            if (user != null) {
                if (user.getPassword().equals(oldPassword)) {
                    user.setPassword(newPassword);
                    userRepository.update();
                } else {
                    System.out.println("Passwords do not match");
                    return false;
                }
            }
        } catch (Exception e) {
            System.out.println("Passwords do not match");
            return false;
        }

        System.out.println("Password changed successfully");
        return true;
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
        User userToDelete = (User) currentUser;

        // remove user
        userRepository.delete(userToDelete);

        // Save changes
        userRepository.update();
        sessionManager.logout();

        System.out.println("Account deleted successfully");

        return true;
    }

}