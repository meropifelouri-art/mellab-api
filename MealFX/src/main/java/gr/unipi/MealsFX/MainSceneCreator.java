package gr.unipi.MealsFX;

import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;

public class MainSceneCreator implements EventHandler<MouseEvent> {
	FlowPane rootFlowPane;
	Button mealsBtn, randomMealBtn, favoriteBtn, cookedBtn;
	int width, height;
	
	
	
	public MainSceneCreator(int width, int height) {
		
		this.width=width;
		this.height=height;
		rootFlowPane=new FlowPane();
    	mealsBtn=new Button("Meals");
    	mealsBtn.setMinSize(120, 30);
    	randomMealBtn=new Button("Random Meal");
    	randomMealBtn.setMinSize(120, 30);
    	favoriteBtn= new Button("Favorite");
    	favoriteBtn.setMinSize(120, 30);
    	cookedBtn= new Button("Cooked");
    	cookedBtn.setMinSize(120, 30);
    	
    	rootFlowPane.getChildren().add(mealsBtn);
    	rootFlowPane.getChildren().add(randomMealBtn);
    	rootFlowPane.getChildren().add(favoriteBtn);
    	rootFlowPane.getChildren().add(cookedBtn);
    	rootFlowPane.setHgap(10);
    	rootFlowPane.setAlignment(Pos.CENTER);
    	
    	mealsBtn.setOnMouseClicked(this);
    	randomMealBtn.setOnMouseClicked(this);
    	favoriteBtn.setOnMouseClicked(this);
    	cookedBtn.setOnMouseClicked(this);
	}
	
	Scene createScene() {
		Scene s= new Scene(rootFlowPane, width, height);
		return s;
	
	}
	
    	
    	


	@Override
	public void handle(MouseEvent event) {
		if(event.getSource()==mealsBtn) {
   		 App.primaryStage.setTitle("Meal Window");
   		 App.primaryStage.setScene(App.mealScene);
   		}
   		 else if(event.getSource()==randomMealBtn)
   			System.out.println("You clicked on Button Random Meal");
   			
   			else if(event.getSource()==favoriteBtn)
   				System.out.println("You clicked on Button Favourite");
   		
   			else if(event.getSource()==cookedBtn)
   				System.out.println("You clicked on Button Cooked");
   		
		
	}
	
	
	
	
}
