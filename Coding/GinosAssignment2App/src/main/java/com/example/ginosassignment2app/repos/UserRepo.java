package com.example.ginosassignment2app.repos;

import com.example.ginosassignment2app.models.IUser;

import java.util.List;

public class UserRepo implements IUserRepo {

    /// Class for retrieving Objects From JSON file for querying
    /// This class will be called within the Authenicataion Service, AccountManagementSerivce, AccountCreationService
    @Override
    public List<IUser> getUsers() {
        //READ User.JSON
        return null;
    }
}
