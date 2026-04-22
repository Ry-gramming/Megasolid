package com.example.ginosassignment2app;

import com.example.ginosassignment2app.utils.ObservableListClearer;
import com.example.ginosassignment2app.utils.IRepository;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

/**
 * This class is used to manage the scene of the application.
 * It is responsible for loading the fxml files and setting the scene.
 */
public class SceneManager {
    /**
     * Declares a boolean to keep track of the first load of the scene
     */
    private boolean firstLoad = true;
    /**
     * The stage of the application
     */
    private final Stage stage;
    /**
     * The controller factory to be used by the application
     */
    private final ControllerFactory controllerFactory;
    /**
     * The style manager to be used by the application
     */
    private final StyleManager styleManager;
    /**
     * The service container to be used by the application
     */
    private final ServiceContainer serviceContainer;
    /**
     * The list of repositories to be used by the application
     */
    private final List<IRepository> repositories;
    /**
     * The list of observable list clearers to be used by the application
     */
    private final List<ObservableListClearer> observableListClearers;

    private String previousScene;
    private String currentScene;


    /**
     * Constructor for the SceneManager class
     * @param pStage - The stage of the application
     * @param pControllerFactory - The controller factory to be used by the application
     * @param pServiceContainer - The service container to be used by the application
     */
    public SceneManager(Stage pStage, ControllerFactory pControllerFactory, ServiceContainer pServiceContainer) {
        this.stage = pStage;
        this.controllerFactory = pControllerFactory;
        styleManager = new StyleManager(stage);
        serviceContainer = pServiceContainer;
        repositories = serviceContainer.getRepositories();
        observableListClearers = serviceContainer.getObservableListClearers();

    }

    /**
     * This method is used to change the scene of the application.
     * It loads the fxml file and sets the scene.
     * It also clears the memory of the repositories and observable lists.
     * @param fxml - The fxml file to be loaded
     */
    public void changeScene(String fxml){

        try{
            if(!firstLoad){
                previousScene = currentScene;
            }

            FXMLLoader fxmlLoader;




             /// Clears the memory of the repositories

            for (IRepository repository : repositories) {
                repository.clearMemory();
            }



             /// Clears the memory of the observable lists

            for (ObservableListClearer observableListClearer : observableListClearers) {
                observableListClearer.clearList();
            }

            /// Loads the fxml file
            fxmlLoader = new FXMLLoader(App.class.getResource(fxml));

            /// If the location is null, show an error
            if(fxmlLoader.getLocation() == null){
                showSceneChangeError();
                return;
            }

            /// Sets the controller factory to used the service container as a parameter
            fxmlLoader.setControllerFactory(controllerFactory);
            /// Stores the parent node of the scene graph in root
            Parent root = fxmlLoader.load();

            root.setStyle("-fx-font-size: " + styleManager.getFontSize() + ";");
            /// Creates a scene using the parent node


            /// Sets the scene to the stage
            if (stage.getScene() == null) {
                stage.setScene(new javafx.scene.Scene(root));
            } else {
                stage.getScene().setRoot(root);
            }

            root.applyCss();
            root.layout();


            if (!stage.isMaximized()) {
                stage.sizeToScene();
                stage.centerOnScreen();
            }


                /// Shows the stage





            firstLoad = false;
            currentScene = fxml;
            /// If IOException Or IllegalStateException Caught
        /// Show an error
    }catch (IOException | IllegalStateException e){
            showSceneChangeError();
        }
    }

    public boolean isMaximized() {
        return stage.isMaximized();
    }

    /**
     * Getter for the style manager
     *
     * @return - The style manager
     */
    public StyleManager getStyleManager() {
        return styleManager;
    }

    /**
     * Shows an error message when the scene cannot be loaded
     */
    private void showSceneChangeError(){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Unable to load scene");
        alert.setContentText("Unable to load scene");
        alert.showAndWait();
        returnToPreviousScene();
    }
    public void returnToPreviousScene(){
        changeScene(previousScene);
    }
}
