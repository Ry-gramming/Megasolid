package com.example.ginosassignment2app.models;

/**
 * This class handles the construction and of user objects
 * The class implements the IUser interface to allow for use of the methods defined in the interface.
 * The class implements the Recordable interface marking it as a class that can be written to a JSON file.
 */
public class User implements IUser, Recordable, Readable {

    /// Holds info of current user

    private String username;
    private String password;
    private AccessLevel accessLevel;
    private double loyaltyPoints;

    public User(){

    }

    /**
     * Constructor for User Objects
     * @param pusername - The username of the user
     * @param ppassword - The password of the user
     * @param paccessLevel - The access level of the user
     * @param pLoyaltyPoints - The loyalty points of the user
     */
    public User(String pusername, String ppassword, AccessLevel paccessLevel, float pLoyaltyPoints){
        this.username = pusername;
        this.password = ppassword;
        this.accessLevel = paccessLevel;
        this.loyaltyPoints = pLoyaltyPoints;
    }

    public User(IUser user){
        this.username = user.getUsername();
        this.accessLevel = user.getAccessLevel();
        this.loyaltyPoints = user.getLoyaltyPoints();
    }

    //overloaded constructor
    //allows the creation of a user with only a username and password
    // automatically sets accesslevel to customer and loyalty points to 0
    // made with the help of https://www.geeksforgeeks.org/java/constructor-overloading-java/

    /**
     * Overloaded User Constructor used for registration
     * Chains the primary constructor to set the access level to customer and loyalty points to 0
     * @param username - The username of the user
     * @param password - The password of the user
     */
    public User(String username, String password) {
        this(username, password, AccessLevel.CUSTOMER, 0f);
    }





    @Override
    public String getUsername() {
        return username;
    }
    @Override
    public String getPassword() {
        return password;
    }
    @Override
    public void setPassword(String password){
        this.password = password;
    }

    @Override
    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    @Override
    public double getLoyaltyPoints() {
        return loyaltyPoints;
    }

    //Setters - Korben (will set up javadocs at somepoint)

    //Allows updating of password
    public void SetPassword(String password){
        this.password = password;
    }

    //allows changing users access level
    public void SetAccessLevel(AccessLevel accessLevel){
        this.accessLevel = accessLevel;
    }

    //allows updating loyalty points
    @Override
    public void setLoyaltyPoints(double loyaltyPoints){
        this.loyaltyPoints = loyaltyPoints;
    }
}
