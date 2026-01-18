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


public class App extends Application  {
	static Scene mainScene,mealScene;
	static Stage primaryStage;
	
    @Override
    public void start(Stage primaryStage) {
    	this.primaryStage=primaryStage; 
    	
    	
    	
    	MainSceneCreator mainSceneCreator=new MainSceneCreator(650,300);
    	mainScene= mainSceneCreator.createScene();
    	
    	MealSceneCreator mealSceneCreator=new MealSceneCreator(650, 300);
    	mealScene=mealSceneCreator.createScene();
    	
    	
    	
    	
    	
    	
      primaryStage.setTitle("MainFX Window"); 
      primaryStage.setScene(mainScene);
      
      
      
      
      primaryStage.show();
    	
    	
    	
    	
    }
    public static void main(String[] args) {
        launch();
    }
	

}