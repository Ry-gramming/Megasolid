package com.example.ginosassignment2app.services.interfaces;

/**...
 * This interface is used to define the methods that the AccountCreationServices must implement.
 */
public interface IAccountCreationService {

    //checks if username and password are not empty
    boolean validate(String username, String password);

    //checks if username exists, then writes to JSON
    boolean register(String username, String password);
    String getLastError();

}
