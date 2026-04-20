package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.User;

public interface IUserRepo extends IRepository<User>, IWritableRepo<User>{
    User getUser(String username);
    void update();
    void delete(User user);

}
