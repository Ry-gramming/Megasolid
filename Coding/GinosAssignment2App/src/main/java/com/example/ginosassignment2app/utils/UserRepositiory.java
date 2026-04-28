package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserRepositiory implements IUserRepo {

    /**
     * The file reader and writer objects
     */
    private final IFileReader fileReader;
    /**
     * The file object for the users JSON file
     */
    private final IFileWriter fileWriter;
    /**
     * The list of users
     */
    private final File file = new File(GlobalValues.USER_JSON);
    /**
     * The list of users
     */
    private List<User> users;

    /**
     * Constructor for UserRepositiory
     * @param fileReader - The file reader object from the service container
     * @param fileWriter - The file writer object from the service container
     */
    public UserRepositiory(IFileReader fileReader, IFileWriter fileWriter) {
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
    }

    /**
     * Populates the users list from the JSON file
     * @return - Returns true if the file was read successfully, false otherwise
     */
    private boolean populateUsers(){
       try {
           users = fileReader.convertCurrentFile(User.class, file);
           if (users == null) {
               users = new ArrayList<>();
           }
       }catch (IOException e){
           return false;
       }
       return true;
    }

    /**
     * Clears the memory of the users list
     * Used by the ObservableListClearer interface
     * @see ObservableListClearer
     */
    @Override
    public void clearMemory(){
        users = null;
    }

    /**
     * Returns the list of users
     * @return - The list of users
     */
    @Override
    public List<User> getAll(){
        populateUsers();
        return users;
    }


    /**
     * Returns the user with the specified username
     * @param username - The username of the user to retrieve.
     * @return User - The user with the specified username.
     */
    @Override
    public User getUser(String username){
        populateUsers();
        for (User user : users) {
            if(user.getUsername().equals(username)){
                return user;
            }
        }
        return null;
    }

    /**
     * Updates the user in the JSON file
     * @return - Returns true if the user was updated successfully, false otherwise
     */

    /**
     * Adds a user to the JSON file
     * @param user - The user to be added
     * @return - Returns true if the user was added successfully, false otherwise
     */
    @Override
    public boolean add(User user){
        populateUsers();
        users.add(user);
        return saveUsers();
    }
    @Override
    public boolean update(IUser updatedUser) {

        // Load current users from JSON file
        populateUsers();

        // Search for matching user by username
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(updatedUser.getUsername())) {
                users.set(i, (User) updatedUser);
                // Save updated user list to file
                return saveUsers();
            }
        }
        // Return false if user was not found
        return false;
    }

    /**
     * Deletes a user from the JSON file
     * @param user - The user to be deleted
     * @return - Returns true if the user was deleted successfully, false otherwise
     */
    @Override
    public boolean delete(User user){
        if(user == null){
            return false;
        }

        populateUsers();

        for (User currentUser : users) {
            if (currentUser.getUsername().equals(user.getUsername())) {
                users.remove(currentUser);
                return saveUsers();
            }
        }

        return false;
    }

    /**
     * Saves the users list to the JSON file
     * @return - True if the users were saved successfully, false otherwise
     */
    private boolean saveUsers(){

           boolean success = fileWriter.writeValueToFile(users, file);
           clearMemory();
           return success;

    }

}


