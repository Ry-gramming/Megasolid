package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.User;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserRepositiory implements IUserRepo {

    private final IFileReader fileReader;
    private final IFileWriter fileWriter;
    private File file = new File(GlobalValues.USER_JSON);
    private List<User> users;

    public UserRepositiory(IFileReader fileReader, IFileWriter fileWriter) {
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
    }

    private void populateUsers(){
       try {
           users = fileReader.convertCurrentFile(User.class, file);
           if (users == null) {
               users = new ArrayList<>();
           }
       }catch (IOException e){
           throw new RuntimeException("Unable to read USERS from file",e);
       }
    }

    @Override
    public void clearMemory(){
        users = null;
    }

    @Override
    public List<User> getAll(){
        populateUsers();
        return users;
    }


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


    @Override
    public void update(){
        saveUsers();
    }
    @Override
    public void add(User user){
        populateUsers();
        users.add(user);
        saveUsers();
    }
    @Override
    public void delete(User user){
        populateUsers();
        users.remove(user);
        saveUsers();
    }

    private void saveUsers(){
        try {
            fileWriter.writeValueToJSON(users, file);
            clearMemory();
        } catch (IOException e) {
            throw new RuntimeException("Unable to write USERS to file",e);
        }
    }

}


