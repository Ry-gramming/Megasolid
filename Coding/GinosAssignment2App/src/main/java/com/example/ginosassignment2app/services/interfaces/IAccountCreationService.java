package com.example.ginosassignment2app.services.interfaces;

/**
 * This interface is used to define the methods that the AccountCreationServices must implement.
 */
public interface IAccountCreationService {


    boolean validate(String username, String password);


    boolean register(String username, String password);

    String getLastError();

}
