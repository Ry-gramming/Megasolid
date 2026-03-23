package com.example.ginosassignment2app.services.interfaces;
import com.example.ginosassignment2app.models.IUser;

public interface IAccountCreationService {

    //checks if username and password are not empty
    boolean validate(IUser user);

    //checks if username exists, then writes to JSON
    boolean register(IUser user);
}
