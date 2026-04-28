package com.example.ginosassignment2app.services;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.utils.*;

/**
 * This class handles all logic for account creation
 */
public class  AccountCreationService implements IAccountCreationService {


    /// KORBEN

    ///  This class will contain logic for account creation
    /// Class will be used by the AccountCreationController

    private final IUserRepo userRepositiory;


    private String errorMessage;
    @Override
    public String getLastError() {
        return errorMessage;
    }


    public AccountCreationService(IUserRepo userRepositiory) {

        this.userRepositiory = userRepositiory;
    }

    //regular expression each password should follow
    //helped with Tomalak(2010) https://stackoverflow.com/questions/3802192/regexp-java-for-password-validation

    /**
     * Validates a password against the required complexity rules
     * <ul>
     *     <li>Must be at least 8 characters</li>
     *     <li>Contain an uppercase</li>
     *     <li>Contain a lowercase</li>
     *     <li>Contain a number</li>
     *     <li>Contain a symbol</li>
     *     <li>Has no whitespace</li>
     * </ul>
     * @param password the password to validate
     * @return - true if password meets requirements
     */
    private boolean isPasswordValid(String password) {
        return password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!.])(?=\\S+$).{8,}$"
        );
    }


    /**
     * Validates provided username and password
     * <ul>
     *     <li>Username not empty</li>
     *     <li>Password not empty</li>
     *     <li>Password meets complexity requirements</li>
     * </ul>
     *
     * error message stored if validation fails
     *
     *
     * @param username - username to be entered
     * @param password - password to be entered
     * @return - true if fields are valid
     */
    @Override
    public boolean validate(String username , String password) {
        //makes sure username and password fields are not empty
        if (username== null || username.isEmpty()) {
            errorMessage = "Username cannot be empty";
            return false;
        }
        //username cannot be longer than 15 characters
        if (username.length() > 15){
            errorMessage = "Username cannot exceed 15 characters";
            return false;
        }

        if (password == null || password.isEmpty()) {
            errorMessage = "Password cannot be empty";
            return false;
        }

        if(!isPasswordValid(password)) {
            errorMessage = "Password must be at least 8 characters and include at least 1 uppercase, lowercase, number, and symbol.";
            return false;
        }
        return true;
    }


    /**
     * Attempts to register a new user with given requirements
     * <ul>
     *     <li>Validates username and password</li>
     *     <li>Checks if username already exists</li>
     *     <li>Hashes password</li>
     *     <li>Save new user to the repository</li>
     * </ul>
     *
     * Error message stored if registration fails
     *
     * @param username - desired username
     * @param password - desired password
     * @return - true if registration succeeds
     */
    @Override
    public boolean register(String username, String password) {
        //validate username and password complexity
        if(!validate(username, password)) {
            return false;
        }
        try{
            IUser user = userRepositiory.getUser(username);
            if(user != null){
                errorMessage = "Username already exists";
                return false;
            }

            //hashing the password
            String hashedPassword = Encryptor.hashPassword(password);

            User newUser = new User(username, hashedPassword);

            //Add user to list
            userRepositiory.add(newUser);
            return true;
        } catch(Exception e){
            System.out.println("Unable to read/write file during registration.");
            return false;
        }
    }
}
