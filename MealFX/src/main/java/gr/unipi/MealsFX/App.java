package gr.unipi.MealsFX;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * The main App class that extends the JavaFX Application class. When it starts,
 * it creates and keeps the primary stage and the scenes of the application.
 * After this, the scenes are added accordingly.
 */
public class App extends Application  {
	static Scene mainScene, mealScene, favoriteScene, cookedScene;
	static Stage primaryStage;
	
    @Override
    public void start(Stage primaryStage) {
    	 App.primaryStage = primaryStage;
    	 
    	 MealDataManager.loadData(); // Loads the favorites and cooked from their files
    	 
    	 // Using their scene creators, the scenes are created
    	 
    	 MainSceneCreator mainSceneCreator = new MainSceneCreator();
         App.mainScene = mainSceneCreator.createScene();

         MealSceneCreator mealSceneCreator = new MealSceneCreator();
         App.mealScene = mealSceneCreator.createScene();
         
         FavoriteSceneCreator favoriteSceneCreator = new FavoriteSceneCreator();
         App.favoriteScene = favoriteSceneCreator.createScene();
         
         CookedSceneCreator cookedSceneCreator = new CookedSceneCreator();
         App.cookedScene = cookedSceneCreator.createScene();

         App.primaryStage.setTitle("MainFX Window");
         App.primaryStage.setScene(App.mainScene);
         App.primaryStage.show();
     }

     public static void main(String[] args) {
         launch();
     }
 }