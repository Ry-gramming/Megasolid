package com.example.ginosassignment2app;

import com.example.ginosassignment2app.utils.ObservableListClearer;
import com.example.ginosassignment2app.utils.IRepository;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class SceneManager {
    private boolean firstLoad = true;
    private final Stage stage;
    private final ControllerFactory controllerFactory;
    private final StyleManager styleManager;
    private final ServiceContainer serviceContainer;
    private List<IRepository> repositories;
    private List<ObservableListClearer> observableListClearers;


    public SceneManager(Stage pStage, ControllerFactory pControllerFactory, ServiceContainer pServiceContainer) {
        this.stage = pStage;
        this.controllerFactory = pControllerFactory;
        styleManager = new StyleManager(stage);
        serviceContainer = pServiceContainer;
        repositories = serviceContainer.getRepositories();
        observableListClearers = serviceContainer.getObservableListClearers();

    }

    public void changeScene(String fxml) throws IOException {
        try {


            /**
             * Clears the memory of the repositories
             */
            for (IRepository repository : repositories) {
                repository.clearMemory();
            }


            /**
             * Clears the memory of the observable lists
             */
            for (ObservableListClearer observableListClearer : observableListClearers) {
                observableListClearer.clearList();
            }

            /// Loads the fxml file
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml));

            /// Sets the controller factory to used the service container as a parameter
            fxmlLoader.setControllerFactory(controllerFactory);

            /// Stores the parent node of the scene graph in root
            Parent root = fxmlLoader.load();

            root.setStyle("-fx-font-size: " + styleManager.getFontSize() + ";");
            /// Creates a scene using the parent node


            /// Sets the scene to the stage
            if(stage.getScene() == null){
                stage.setScene(new javafx.scene.Scene(root));
            }
            else{
                stage.getScene().setRoot(root);
            }

            root.applyCss();
            root.layout();



            if(!stage.isMaximized()) {
                stage.sizeToScene();
                stage.centerOnScreen();
            }


            /// Shows the stage


        }catch (IOException e){
            e.printStackTrace();
        }
        firstLoad = false;
    }

    public boolean isMaximized() {
        return stage.isMaximized();
    }

    public StyleManager getStyleManager() {
        return styleManager;
    }
}
