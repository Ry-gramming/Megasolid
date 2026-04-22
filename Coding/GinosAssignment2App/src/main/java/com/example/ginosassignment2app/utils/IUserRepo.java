package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;

/**
 * This interface is used to define the methods that the user repository must implement.
 * Extends IRepository and IWritableRepo to provide methods for reading and writing user data.
 * @see IRepository
 * @see IWritableRepo
 */
public interface IUserRepo extends IRepository<User>, IWritableRepo<User>{
    /**
     * Gets the user with the specified username.
     * @param username - The username of the user to retrieve.
     * @return User - The user with the specified username.
     */
    User getUser(String username);

    /**
     * Saves the user to the JSON file
     * @return boolean - True if the user was updated successfully, false otherwise.
     */
    boolean update(IUser user);

    /**
     * Deletes the user from the JSON file
     * @param user - The user to be deleted
     * @return boolean - True if the user was deleted successfully, false otherwise.
     */
    boolean delete(User user);

}
