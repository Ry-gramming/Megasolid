package com.example.ginosassignment2app;

import com.example.ginosassignment2app.models.IUser;

/// https://www.baeldung.com/java-singleton
/// ENUM singleton is thread safe - only one instance can be available
public enum SessionManager {
    INSTANCE;

    private IUser currentUser = null;

    private SessionManager(){;
    }

    public void setCurrentUser(IUser currentUser) {
        this.currentUser = currentUser;
    }

    public IUser getCurrentUser(){
        return currentUser;
    }

    public void logout(){
        currentUser = null;
    }
}
