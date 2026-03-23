package com.example.ginosassignment2app.models;

public class User implements IUser{

    /// Holds info of current user

    private String username;
    private String password;
    private AccessLevel accessLevel;
    private float loyaltyPoints;

    public User(){

    }

    public User(String pUsername, String pPassword, AccessLevel paccessLevel, float pLoyaltyPoints){
        this.username = pUsername;
        this.password = pPassword;
        this.accessLevel = paccessLevel;
        this.loyaltyPoints = pLoyaltyPoints;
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
}
