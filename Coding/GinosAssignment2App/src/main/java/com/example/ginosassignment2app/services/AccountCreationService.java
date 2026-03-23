package com.example.ginosassignment2app.services;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import com.example.ginosassignment2app.utils.Encryptor;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class AccountCreationService implements IAccountCreationService {

    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Customers.JSON");

    private final IFileWriter fileWriter;
    private final IFileReader fileReader;

    public AccountCreationService(IFileReader fileReader, IFileWriter fileWriter){
    this.fileWriter = fileWriter;
    this.fileReader = fileReader;
    }

    public String createAccount(String username, String password){
        try {
            List<User> users = fileReader.convertCurrentFile(User.class, file);

            for (User user : users){
                if (user.getUsername().equalsIgnoreCase(username)){
                    System.out.println("username taken");
                    return "Username Taken Try Again";
                }
            }
            String hashedPassword = Encryptor.hashPassword(password);
            User newUser = new User(username, hashedPassword, AccessLevel.CUSTOMER, 0f);
            users.add(newUser);
            fileWriter.writeValueToJSON(users, file);
            System.out.println("account created");
            return "Account Created";

        }catch (IOException e){
            e.printStackTrace();
            return "Unable to register user";
        }
    }
    /// KORBEN

    ///  This class will contain logic for account creation
    /// Class will be used by the AccountCreationController
}
