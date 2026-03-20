package com.example.ginosassignment2app.utils;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {


    public DB() throws SQLException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public Connection getConnection(){
        try{
            Connection con = DriverManager.getConnection("jdbc:mysql://172.16.11.22:3306/mcdr1_24_megasolid", "mcdr1_24_docbobbo", "");
            return con;
        } catch(SQLException e){
            e.printStackTrace();
            return null;
        }
    }



}


Gq6twqt@?EIoj67i