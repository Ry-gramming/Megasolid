package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.services.interfaces.IAccountManagementService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;

public class AccountManagementService implements IAccountManagementService {
    ///  This class will contain logic for account management
    /// Class will be used by the AccountManagementController


    private ISessionManager sessionManager;
    public AccountManagementService (ISessionManager pSessionManager)
    {
        this.sessionManager = pSessionManager;
    }

    public String getUsername(){
        System.out.println(sessionManager);
        return sessionManager.getCurrentUser().getUsername();

    }
    /// KORBEN AND CALLUM (Account Deletion) (Password Changing)
}
