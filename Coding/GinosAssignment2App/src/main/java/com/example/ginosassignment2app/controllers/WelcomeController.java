package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.utils.JSONReader;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.File;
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
        products = reader.convertCurrentFile(Product.class,file);
        try {
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(products);
            System.out.println(json);
        }catch (Exception e){
            e.printStackTrace();
        }
    }




    @FXML
    private void proceedToLogin(ActionEvent event){
        System.out.println("clicked");
        App.changeScene("/com/example/ginosassignment2app/FXML/login.fxml");
        viewMenu();
    }
}
