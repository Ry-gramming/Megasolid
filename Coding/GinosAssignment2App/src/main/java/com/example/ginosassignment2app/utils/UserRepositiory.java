package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.User;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class UserRepositiory implements IRepository {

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
        }catch (IOException e){
            e.printStackTrace();
            users = List.of();
        }
    }

    @Override
    public void clearMemory(){
        users = List.of();
    }

    public List<User> getUsers(){
        populateUsers();
        return users;
    }


    public IUser getUser(String username){
        populateUsers();
        for (User user : users) {
            if(user.getUsername().equals(username)){
                return user;
            }
        }
        return null;
    }

    public void updateUser(){
        saveUsers();
    }

    public void addUser(User user){
        populateUsers();
        users.add(user);
        saveUsers();
    }

    public void removeUser(User user){
        populateUsers();
        users.remove(user);
        saveUsers();
    }

    private void saveUsers(){
        try{
        fileWriter.writeValueToJSON(users, file);
        clearMemory();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

}


