package com.example.ginosassignment2app.repos;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.JSONReader;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class MenuRepo {


    private final File menuFile = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Products.JSON");
    /// CLASS FOR GETTING PRODUCTS FROM JSON AND ADDING THEM TO MENU

    List<Product> productList;
    private final IFileReader fileReader;
    public MenuRepo(IFileReader fileReader){
     this.fileReader = fileReader;
    }

    private void getMenu(){
        try {
            productList = fileReader.convertCurrentFile(Product.class, menuFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
