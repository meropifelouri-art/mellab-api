package gr.unipi.MealsFX;

import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;

/**
 * The MainSceneCreator class is a scene creator which creates and handles the main scene.
 * It keeps the main three buttons, mealsBtn, favoriteBtn and cookedBtn. It directly
 * implements the EventHandler<MouseEvent> interface.
 */
public class MainSceneCreator implements EventHandler<MouseEvent> {
	
	FlowPane rootFlowPane;
	Button mealsBtn, favoriteBtn, cookedBtn;
	private String btnStyle = "-fx-background-color: #556B2F; " + 
            "-fx-text-fill: white; " +
            "-fx-font-size: 20px; " + 
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 15; " + // circular corners
            "-fx-cursor: hand;";            // hand on mouse
	
	/**
     * The MainSceneCreator constructor creates the Main scene.
     */
	public MainSceneCreator() {
	
		/* Inside the rootFlowPane FlowPane there is the meals button,
		 * the favorites button and the cooked button */
		rootFlowPane=new FlowPane();
		rootFlowPane.setStyle("-fx-background-color: #F0F5E5;");
		
    	mealsBtn=new Button("SEARCH RECIPES");
    	mealsBtn.setMinSize(250, 150);
    	
    	favoriteBtn= new Button("MY FAVORITES");
    	favoriteBtn.setMinSize(250,150);
    	
    	cookedBtn= new Button("COOKED HISTORY");
    	cookedBtn.setMinSize(250, 150);
    	
    	mealsBtn.setStyle(btnStyle);
        favoriteBtn.setStyle(btnStyle);
        cookedBtn.setStyle(btnStyle);
    	
    	rootFlowPane.getChildren().add(mealsBtn);
    	
    	rootFlowPane.getChildren().add(favoriteBtn);
    	rootFlowPane.getChildren().add(cookedBtn);
    	rootFlowPane.setHgap(40);
    	rootFlowPane.setAlignment(Pos.CENTER);
    	
    	// Events
    	mealsBtn.setOnMouseClicked(this);
    	favoriteBtn.setOnMouseClicked(this);
    	cookedBtn.setOnMouseClicked(this);
	}
	
	Scene createScene() {
		 return new Scene(rootFlowPane, 1100, 700);
	}

	@Override
	public void handle(MouseEvent event) {
		if(event.getSource() == mealsBtn) {
			MealSceneCreator mealCreator = new MealSceneCreator();
	        App.primaryStage.setScene(mealCreator.createScene());
	        App.primaryStage.setTitle("Meal Lab - Search");
   		}
   		else if(event.getSource() == favoriteBtn) {
   			// Switch to Favorites Scene
   			FavoriteSceneCreator fav = new FavoriteSceneCreator();
            App.primaryStage.setScene(fav.createScene());
            App.primaryStage.setTitle("Meal Lab - Favorites");
   		}
   		else if(event.getSource() == cookedBtn) {
   			// Switch to Cooked Scene
   			CookedSceneCreator cooked = new CookedSceneCreator();
            App.primaryStage.setScene(cooked.createScene());	
            App.primaryStage.setTitle("Cooked History");
   		}
	}
	
}