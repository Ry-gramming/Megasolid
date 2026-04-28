package com.example.ginosassignment2app.utils;
import org.mindrot.jbcrypt.BCrypt;


/**
 * This class is used to encrypt passwords
 * It uses BCrypt to hash passwords
 * It also verifies passwords
 * Resources: Vinsloev Academy (2019) https://youtu.be/RqXpQMUkGto
 */
public class Encryptor {

    /**
     * This method hashes a password using BCrypt
     * Static for global access
     * @param password - The password to be hashed
     * @return - The hashed password
     */
    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    /***
     * This method verifies a password using BCrypt
     * Static for global access
     * @param password - The password to be verified
     * @param hashedPassword - The hashed password to be verified against
     * @return - Returns true if the password is valid, false otherwise
     */
    public static boolean verifyPassword (String password, String hashedPassword) {
        if(password == null || !hashedPassword.startsWith("$2")){
            return false;
        }
        return BCrypt.checkpw(password, hashedPassword);
    }
}
