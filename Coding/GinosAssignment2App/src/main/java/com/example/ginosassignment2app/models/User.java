package com.example.ginosassignment2app.models;

public class User implements IUser{

    /// Holds info of current user

    private String username;
    private String password;
    private AccessLevel accessLevel;

    public User(){

    }

    public User(String pusername, String ppassword, AccessLevel paccessLevel){
        this.username = pusername;
        this.password = ppassword;
        this.accessLevel = paccessLevel;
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
    public String getAccessLevel() {
        return accessLevel.toString();
    }
}
