package com.example.ginosassignment2app.models;

/**...
 *
 */

public interface IUser {

    String getUsername();
    String getPassword();
    AccessLevel getAccessLevel();
    float getLoyaltyPoints();
}
