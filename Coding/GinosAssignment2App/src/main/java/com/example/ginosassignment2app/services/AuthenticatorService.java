package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AuthenticatorService implements IAuthenticationService {
    ///  This class will contain logic for authentication
    /// Class will be used by the AuthenticationService
    ///


    private final IFileWriter fileWriter;
    private final IFileReader fileReader;

    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Customers.JSON");

    public AuthenticatorService(IFileReader pFileReader, IFileWriter pFileWriter) {
        fileReader = pFileReader;
        fileWriter = pFileWriter;
    }

    /// CALLUM

    @Override
    public boolean login(String username, String password) {

        IUser user = findUser(username);

        return validatePassword(user, password);
    }


    private IUser findUser(String username){
        IUser foundCustomer = null;
        try{
            List<User> customers = new ArrayList<>();
            customers = fileReader.convertCurrentFile(User.class, file);

            if(customers!=null){
                for (User customer : customers){
                    if (customer.getUsername().equals(username)){
                        foundCustomer = customer;
                    }
                }
            }
            else{
                return null;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return foundCustomer;
    }
    private boolean validatePassword(IUser customer, String password){
        if(customer.getPassword().equals(password)){
            System.out.println("Login successful");
            return true;

        }
        else{
            System.out.println("Password does not match");
            return false;
        }
    }
}
