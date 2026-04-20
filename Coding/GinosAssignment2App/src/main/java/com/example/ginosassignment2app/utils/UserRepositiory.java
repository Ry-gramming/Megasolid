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
    public boolean update(){
        return saveUsers();
    }
    @Override
    public boolean add(User user){
        populateUsers();
        users.add(user);
        return saveUsers();
    }
    @Override
    public boolean delete(User user){
        if(user == null){
            return false;
        }
        populateUsers();
        if(!users.contains(user)){
            return false;
        }

        users.remove(user);
        return saveUsers();
    }

    private boolean saveUsers(){

           boolean success = fileWriter.writeValueToJSON(users, file);
           clearMemory();
           return success;

    }

}


