package com.example.ginosassignment2app.models;

/***
 * This interface is used to define the methods that are common to all user types
 * The methods are used to get and set the user information
 */
public interface IUser {
    /**
     * This method returns the username of the user
     * @return String - The username of the user
     */
    String getUsername();

    /**
     * This method returns the password of the user
     * @return String - The password of the user
     */
    String getPassword();

    /**
     * This method returns the access level of the user
     * @return AccessLevel - The access level of the user
     */
    AccessLevel getAccessLevel();

    /**
     * This method returns the loyalty points of the user
     * @return double - The loyalty points of the user
     */
    double getLoyaltyPoints();

    /**
     * This method sets the loyalty points of the user
     * @param points - The loyalty points to set
     */
    void setLoyaltyPoints(double points);

    /**
     * This method sets the password of the user
     * @param password - The password to set
     */
    void setPassword(String password);
}
