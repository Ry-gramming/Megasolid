package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.SessionManager;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.example.ginosassignment2app.utils.Encryptor;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.sun.source.tree.TryTree;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AuthenticatorService implements IAuthenticationService {
    ///  This class will contain logic for authentication
    /// Class will be used by the AuthenticationService
    ///

    private final IFileReader fileReader;

    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Customers.JSON");

    public AuthenticatorService(IFileReader pFileReader) {
        fileReader = pFileReader;
    }

    /// CALLUM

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


    private IUser findUser(String username) throws IOException {
            List<User> customers;
            customers = fileReader.convertCurrentFile(User.class, file);
            for (User customer : customers){
                if (customer.getUsername().equals(username)){
                    return customer;
                }
            }
        return null;
    }
    private boolean validatePassword(IUser customer, String password) throws NullPointerException{
        String userPassword = customer.getPassword().trim();
        if(Encryptor.verifyPassword (password,userPassword)){
            System.out.println("Login successful");
            ///Ensures The logged-in user can be found globally
            SessionManager.INSTANCE.setCurrentUser(customer);
            return true;
        }
        else{
            System.out.println("Password does not match");
            return false;
        }
    }
}
