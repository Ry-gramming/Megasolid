package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.IUserController;
import com.example.ginosassignment2app.utils.Encryptor;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.UserRepositiory;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * This class handles the authentication of users
 * It is used by the AuthenticationService
 */
public class AuthenticatorService implements IAuthenticationService {
    ///  This class will contain logic for authentication
    /// Class will be used by the AuthenticationService
    ///

    private final UserRepositiory userRepositiory;
    private final IUserController sessionManager;


    /**
     * The constructor for the authentication service
     * @param
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public AuthenticatorService(UserRepositiory userRepositiory, IUserController pSessionManager)
    {
        this.userRepositiory = userRepositiory;
        this.sessionManager = pSessionManager;
    }

    /// CALLUM - add proper error checking (Try and catches)

    /**
     * This method is used to authenticate a user
     * @param username - The username of the user
     * @param password - The password of the user
     * @return - Returns true if the user is authenticated, false otherwise
     */
    @Override
    public boolean login(String username, String password) {

        try {
            IUser user = findUser(username);
            return validatePassword(user, password);
        }catch (IOException e){
            System.out.println("Unable To Read File");
            return false;
        }catch (NullPointerException e){
            System.out.println("User is Null");
            return false;
        }

    }

    /**
     * This method is used to find a user in the JSON file
     * @param username - The username of the user
     * @return - Returns the user if found, null otherwise
     * @throws IOException - Throws an exception if the file cannot be read
     */
    private IUser findUser(String username) throws IOException {
            IUser user = userRepositiory.getUser(username);
            return user;
    }

    public void clearUsers(){
        userRepositiory.clearMemory();
    }


    /**
     *  This method is used to validate the password of a user
     *  It uses the Encryptor class to verify the password
     *  If the password is valid, the user set
     * @param customer - The user to validate
     * @param password - The inputed password to validate
     * @return - Returns true if the password is valid, false otherwise
     * @throws NullPointerException - Throws an exception if the user is null
     */
    private boolean validatePassword(IUser customer, String password) throws NullPointerException{

        if(Encryptor.verifyPassword(password, customer.getPassword())){
            System.out.println("Login successful");
            System.out.println(customer.getUsername());
            ///Ensures The logged-in user can be found globally
            sessionManager.updateUser(customer);
            userRepositiory.clearMemory();
            System.out.println(sessionManager);

            return true;

        }
        else{
            System.out.println("Password does not match");
            userRepositiory.clearMemory();
            return false;
        }
    }
}
