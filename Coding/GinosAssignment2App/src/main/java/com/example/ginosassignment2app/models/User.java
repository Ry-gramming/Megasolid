package com.example.ginosassignment2app.models;

public class User implements IUser{

    /// Holds info of current user

    private String username;
    private String password;
    private AccessLevel accessLevel;

    public User(String username, String password, AccessLevel accessLevel){
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    @Override
    public String getUsername() {
        return "";
    }
    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public String getAccessLevel() {
        return "";
    }
}
