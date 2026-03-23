package com.example.ginosassignment2app.services;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;

import java.io.File;
import java.io.IOException;
import java.util.List;


public class AccountCreationService implements IAccountCreationService {


    /// KORBEN

    ///  This class will contain logic for account creation
    /// Class will be used by the AccountCreationController

    private final IFileReader fileReader;
    private final IFileWriter fileWriter;

    /// SET The file to be used for storing customer information
    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Customers.JSON");

    /**...
     * TransctionLog Service Constructor
     * @param fileReader - Takes a IFileReader object defined in the service container
     * @param fileWriter - Takes a IFileWriter object defined in the service container
     */
    public AccountCreationService(IFileReader fileReader, IFileWriter fileWriter) {
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
    }

    @Override
    public boolean validate(IUser user) {
        //makes sure username and password fields are not empty
        if (user.getUsername()== null || user.getUsername().isEmpty()) {
            return false;
        }
        if (user.getPassword()== null || user.getPassword().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public boolean register(IUser user) {
        try{
            //Reads existing user information from JSON file
            List<User> customer = fileReader.convertCurrentFile(User.class, file);

            //checks if username already exists in JSON file
            for(User existing: customer) {
                if(existing.getUsername().equals(user.getUsername())) {
                    return false; //username has been taken
                }
            }

            //Add user to list
            customer.add((User)user);

            //Write list to JSON file
            fileWriter.writeValueToJSON(customer, file);
            return true;
        } catch(Exception e){
            System.out.println("Unable to read/write file during registration.");
            return false;
        }
    }
}
