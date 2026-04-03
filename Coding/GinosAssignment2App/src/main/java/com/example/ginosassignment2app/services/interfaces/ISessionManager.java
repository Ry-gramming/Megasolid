package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.IUser;

/**...
 * This interface is used to define the methods that the session manager must implement.
 */
public interface ISessionManager {

     IUser getCurrentUser();

     void logout();
}
