package com.example.ginosassignment2app;

import com.example.ginosassignment2app.models.IUser;

/// https://www.baeldung.com/java-singleton
/// ENUM singleton is thread safe - only one instance can be available

/**...
 * This enum holds the current application user for retrieval by other classes.
 */
public enum SessionManager {
    INSTANCE;

    private IUser currentUser = null;

    private SessionManager(){;
    }

    public void setCurrentUser(IUser currentUser) {
        this.currentUser = currentUser;
    }

    public IUser getCurrentUser() throws NullPointerException{
        return currentUser;
    }

    public void logout(){
        currentUser = null;
    }
}
