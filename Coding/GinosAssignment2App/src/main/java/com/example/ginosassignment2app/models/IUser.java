package com.example.ginosassignment2app.models;

/***
 * This interface is used to define the methods that are common to all user types
 * The methods are used to get and set the user information
 */
public interface IUser {
    String getUsername();
    String getPassword();
    AccessLevel getAccessLevel();
    double getLoyaltyPoints();
    void setLoyaltyPoints(double points);
    void setPassword(String password);
}
