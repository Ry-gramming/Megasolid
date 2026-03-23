package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.Product;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MenuController {

    public  MenuController(ServiceContainer serviceContainer) {
        /// Korben
    }

    @FXML
    private ChoiceBox milkType;
    private List<Product> products;

    @FXML
    private Spinner count;

    @FXML
    private GridPane menuGrid;

    public void initialize(){
        products = new ArrayList<>(data());

        int column = 0;
        int row = 1;

        try{
            for (int i = 0; i < products.size(); i++){
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("/com/example/ginosassignment2app/FXML/product.fxml"));
                AnchorPane productItem = fxmlLoader.load();

                ProductController productController = fxmlLoader.getController();
                productController.setData(products.get(i));

                if(column == 2){
                    column = 0;
                    ++row;
                }

                menuGrid.add(productItem,column++,row);

                GridPane.setMargin(productItem, new Insets(0));

            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private List<Product> data(){
        List<Product> productList = new ArrayList<>();

        Product product = new Product("Jim",0f,null,"Bad");
        productList.add(product);
        product = new Product("Jim",0f,null,"Bad");
        productList.add(product);
        product = new Product("Jim",0f,null,"Bad");
        productList.add(product);
        return productList;
    }
}
////https://youtu.be/NHPLjIkrNvI
///Video used