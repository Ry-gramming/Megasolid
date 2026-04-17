package com.example.ginosassignment2app.services;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.Recordable;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.Encryptor;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.example.ginosassignment2app.utils.UserRepositiory;

import java.io.File;
import java.util.List;


public class  AccountCreationService implements IAccountCreationService {


    /// KORBEN

    ///  This class will contain logic for account creation
    /// Class will be used by the AccountCreationController

    private final UserRepositiory userRepositiory;





    /// SET The file to be used for storing customer information
    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Users.JSON");

    private String errorMessage;
    @Override
    public String getLastError() {
        return errorMessage;
    }


    public AccountCreationService(UserRepositiory userRepositiory) {

        this.userRepositiory = userRepositiory;
    }

    //regular expression each password should follow
    //helped with https://stackoverflow.com/questions/3802192/regexp-java-for-password-validation
    private boolean isPasswordValid(String password) {
        return password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!.])(?=\\S+$).{8,}$"
        );
    }

    @Override
    public boolean validate(String username , String password) {
        //makes sure username and password fields are not empty
        if (username== null || username.isEmpty()) {
            errorMessage = "Username cannot be empty";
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
            userRepositiory.addUser(newUser);
            return true;
        } catch(Exception e){
            System.out.println("Unable to read/write file during registration.");
            return false;
        }
    }
}
