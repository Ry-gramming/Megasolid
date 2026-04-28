package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.io.IOException;

import static com.example.ginosassignment2app.utils.GlobalValues.PRODUCT_DETAIL_FXML;

/**
 * This class handles all interactions between the user and MenuView to services (buisness logic).
 */
public class MenuController {
    ///KORBEN
    private final   IMenuService menuService;
    private final ICartService cartService;
    private ProductController productController;
    private final SceneManager sceneManager = App.getSceneManager();

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pCartService - The ICartService object from the service container, used to manage cart operations
     * @param pMenuService - The IMenuService object from the service container, used to retrieve menu products
     */
    public MenuController(IMenuService pMenuService, ICartService pCartService) {
        this.menuService = pMenuService;
        this.cartService = pCartService;

    }

    @FXML
    private ListView<Product> productListView;

    @FXML
    private VBox productDetailsBox;


    /**
     * Initialise the menu
     * <ul>
     *     <li>Load all products into ListView</li>
     *     <li>Set up listener to update product details when a products is selected</li>
     *     <li>Load product detail components </li>
     * </ul>
     */
    @FXML
    public void initialize(){
        //load all products into the ListView
        //list view help from: Pomarolli, A.(2016) https://examples.javacodegeeks.com/java-development/desktop-java/javafx/listview-javafx/javafx-listview-example.
        productListView.getItems().addAll(menuService.getAllProducts());

        //listener added to look for any selection changes into the listView
        productListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> showProductDetails(newValue));
            Node productDetails = null;
            try {
                /// Resource used for putting fxml within another was created by (Andrey, 2012) - See Doc Reference list.
                FXMLLoader loader = new FXMLLoader(getClass().getResource(PRODUCT_DETAIL_FXML));
                productController = new ProductController(cartService);

                loader.setController(productController);
                try {
                    productDetails = loader.load();
                } catch (IOException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                    sceneManager.changeScene(GlobalValues.CUSTOMER_HOME_FXML);
                    return;
                }
                productDetailsBox.getChildren().add(productDetails);
            } catch (NullPointerException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Unable to load product details");
                alert.setContentText("Try again later.");
                alert.showAndWait();
                sceneManager.changeScene(GlobalValues.CUSTOMER_HOME_FXML);
            }

    }

    //updates the details panel to show name, cost, description and add-ons for selected item

    /**
     * Updates product detail panel with the information of selected item
     * @param product - product selected from list view
     */
    private void showProductDetails(Product product){
        productController.setProduct(product);
    }


}
