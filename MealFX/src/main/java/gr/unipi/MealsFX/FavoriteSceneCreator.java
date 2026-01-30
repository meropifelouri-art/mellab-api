package gr.unipi.MealsFX;

import java.util.List;

import gr.unipi.meallab.exception.MealLabAPIException;
import gr.unipi.meallab.model1.MealDetails;
import gr.unipi.meallab.model1.MealInfo;
import gr.unipi.meallab.services.MealAPIService;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Callback;

/**
 * The FavoriteSceneCreator class is a scene creator which creates and handles the favorites
 * scene. It keeps the addToCookedBtn field and inherits the showDetailsBtn,
 * the backBtn, the removeFromFavoritesBtn and the removeFromCookedBtn fields from
 * the OtherSceneCreator class. It also inherits many more fields and methods from the
 * OtherSceneCreator class and implements the EventHandler<MouseEvent> interface.
 */
public class FavoriteSceneCreator extends OtherSceneCreator {
	
    Button addToCookedBtn;

    /**
     * The FavoriteSceneCreator constructor creates the Favorites scene.
     */
    public FavoriteSceneCreator() {
    	
    	/* Inside the rootPane BorderPane there is the top container, the meals
         * table and the meal details box */
        rootPane = new BorderPane();
    	rootPane.setPadding(new Insets(20));
    	rootPane.setStyle(BG_COLOR);
  	    
    	// -------------------------------------------
        // --- Top (Top Container) ---
    	createTopContainer("Favorite - TheMealDB");
        rootPane.setTop(topContainer);
        
        // -------------------------------------------
        // --- Center (Meals Table) ---
        createMealTableView();
        
        // --- Fill Table ---
        // 1. Before we add meals in the table, we clear it
        mealTableView.getItems().clear();
        
        // 2. We take the Favorites list from the Manager (MealDataManager class)
        List<MealDetails> favs = MealDataManager.getFavorites();
        
        System.out.println("Loading Favorites... Found: " + favs.size());
        
        // 3. We convert every MealDetails object to MealInfo object
        //    and we fill it in the table
        for (MealDetails m : favs) {
            MealInfo info = new MealInfo(
            	m.getIdMeal(), m.getStrMeal(), m.getStrMealThumb()
            );
            mealTableView.getItems().add(info);
        }
        // --------------------------------
        
        rootPane.setCenter(mealTableView);
        
        // --- Right (Details) ---
        createDetailsBox();
        rootPane.setRight(detailsBox);

        // Events
        removeFromFavoritesBtn.setOnMouseClicked(this);
        addToCookedBtn.setOnMouseClicked(this);
        showDetailsBtn.setOnMouseClicked(this);
        backBtn.setOnMouseClicked(this);
    }
    
    /**
     * The createTopContainer method builds the top container. This time it only
     * contains some buttons and the back button. There is no search field.
     * 
     * @param title the text to show as a title on the top of the scene
     */
    @Override
    protected void createTopContainer(String title) {
    	
    	// We create the topContainer with the topControls inside of it
    	// We add buttons inside of the topControls FlowPane
    	
    	topContainer = new VBox(15);
    	topContainer.setAlignment(Pos.CENTER);
    	topContainer.setPadding(new Insets(0, 0, 20, 0));
    	
    	titleLbl = new Label(title);
    	titleLbl.setFont(Font.font("Verdana", FontWeight.BOLD, 28));
    	titleLbl.setStyle("-fx-text-fill: #2F4F4F;");
        
        topControls = new FlowPane();
        topControls.setHgap(15);
        topControls.setVgap(10);
        topControls.setAlignment(Pos.CENTER);
        
        backBtn = new Button("<- Back");
        backBtn.setStyle(GRAY_GREEN_BTN);
        
        removeFromFavoritesBtn = new Button("Remove From Favorites");
        removeFromFavoritesBtn.setStyle(OLIVE_BTN);
        
        addToCookedBtn = new Button("Add To Cooked");
        addToCookedBtn.setStyle(OLIVE_BTN);

        topControls.getChildren().addAll(backBtn, removeFromFavoritesBtn, addToCookedBtn);
        
        topContainer.getChildren().addAll(titleLbl, topControls);
    }
    
	@Override
	public void handle(MouseEvent event) {
		
		if (event.getSource() == backBtn) {
			// Change scene back to Main Scene
			App.primaryStage.setTitle("Meal Lab Main");
            App.primaryStage.setScene(App.mainScene);
        }
        else if (event.getSource() == removeFromFavoritesBtn) {
        	removeFromFavorites();
        }
        
        else if (event.getSource() == addToCookedBtn) {
        	// Check: Verify if a meal is selected in the TableView
            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();

            if (selected != null) {
            	
            	//  Transfer meal from 'Favorites' to 'Cooked'
                
                // 1. Add to the Cooked list using the parent's (OtherSceneCreator) logic
                super.addToCooked();

                // 2. Immediately remove from current Favorites list using local method
                removeFromFavorites();
                
             // This sequence effectively performs a "Move" operation between JSON files
            } else {
            	// Validation: Prompt user if no selection exists
                showError("Selection Error", "Please select a meal to move.");
            }
        }
        
		else if (event.getSource() == showDetailsBtn) {
            super.showDetails();
        }
	}
	
	private void removeFromFavorites() {
		
		// 1. We find which meal was selected in the table
        MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
        
        if (selected != null) {
        	// 2. Remove from table
            mealTableView.getItems().remove(selected);
            
            // 3. Remove from the JSON file
            MealDataManager.removeFromFavoritesById(selected.getIdMeal());
            
            // 4. Clear details if needed
            if (currentDisplayedMeal != null && currentDisplayedMeal.getIdMeal().equals(selected.getIdMeal())) {
                detailsArea.clear();
                mealImageView.setImage(null);
                currentDisplayedMeal = null;
            }
            
            System.out.println("Removed from Favorites: " + selected.getStrMeal());
        } else {
            showError("Selection Error", "Please select a meal to remove.");
        }
	}

}
