package com.example.ginosassignment2app.models;

public class User implements IUser{

    /// Holds info of current user

    private String username;
    private String password;
    private AccessLevel accessLevel;
    private float loyaltyPoints;

    public User(){

    }

    public User(String pusername, String ppassword, AccessLevel paccessLevel, float pLoyaltyPoints){
        this.username = pusername;
        this.password = ppassword;
        this.accessLevel = paccessLevel;
        this.loyaltyPoints = pLoyaltyPoints;
    }

    //overloaded constructor
    //allows the creation of a user with only a username and password
    // automatically sets accesslevel to customer and loyalty points to 0
    // made with the help of https://www.geeksforgeeks.org/java/constructor-overloading-java/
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
    public float getLoyaltyPoints() {
        if (accessLevel == AccessLevel.CUSTOMER){
            return loyaltyPoints;
        }
        else{
            return 0;
        }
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
    public void SetLoyaltyPoints(float loyaltyPoints){
        this.loyaltyPoints = loyaltyPoints;
    }
}
