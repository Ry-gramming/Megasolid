package com.example.ginosassignment2app.utils;
import org.mindrot.jbcrypt.BCrypt;

/// https://youtu.be/RqXpQMUkGto

public class Encryptor {

    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    public static boolean verifyPassword (String password, String hashedPassword) {
        if(password == null || !hashedPassword.startsWith("$2")){
            return false;
        }
        return BCrypt.checkpw(password, hashedPassword);
    }
}
