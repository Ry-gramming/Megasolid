package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.utils.JSONReader;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class WelcomeController {

    public WelcomeController(ServiceContainer serviceContainer) {

    }


    /// THIS METHOD WAS USED FOR TESTING DESERIALIZATION OF JSON OBJECT INTO JAVA OBJECTS
    /// NESTED ARRAYS ARE HANDLED AUTOMATICALLY

    public void viewMenu(){
        ObjectMapper mapper = new ObjectMapper();
        JSONReader reader = new JSONReader(mapper);
        File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Products.JSON");
        List<Product> products;
        try {
            products = reader.convertCurrentFile(Product.class, file);
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(products);
            System.out.println(json);
        }catch (IOException e){
            e.printStackTrace();
            System.out.println("Unable to read file");
        }
    }



    @FXML
    private void proceedToLogin(ActionEvent event){
        System.out.println("clicked");
        App.changeScene("/com/example/ginosassignment2app/FXML/menuView.fxml");
    }
    @FXML
    private void proceedToRegister(ActionEvent event){
        System.out.println("clicked");
        App.changeScene("/com/example/ginosassignment2app/FXML/accountCreationView.fxml");
    }
}
