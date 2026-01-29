package gr.unipi.MealsFX;

import java.util.List;

import javafx.util.Callback;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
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

import gr.unipi.meallab.exception.MealLabAPIException;
import gr.unipi.meallab.model1.MealDetails;
import gr.unipi.meallab.model1.MealInfo;
import gr.unipi.meallab.services.MealAPIService;
import javafx.event.EventHandler;

/**
 * The MealSceneCreator class is a scene creator which creates and handles the meals
 * scene. It keeps almost all of the buttons, text fields and labels of the app (searchByIngredientBtn,
 * searchMealBtn, randomMealBtn, addToFavoritesBtn, addToCookedBtn) and inherits the
 * showDetailsBtn, the backBtn, the removeFromFavoritesBtn and the removeFromCookedBtn fields from
 * the OtherSceneCreator class. It also inherits many more fields and methods from the
 * OtherSceneCreator class and implements the EventHandler<MouseEvent> interface.
 */
public class MealSceneCreator extends OtherSceneCreator {

	Label searchLbl;
	TextField paramField;
    Button searchByIngredientBtn, searchMealBtn, randomMealBtn;
    Button addToFavoritesBtn, addToCookedBtn;

    /**
     * The MealSceneCreator constructor creates the Meals scene.
     */
    public MealSceneCreator() {
    	
    	/* Inside the rootPane BorderPane there is the top container, the meals
         * table and the meal details box */
    	rootPane = new BorderPane();
        rootPane.setPadding(new Insets(20));
        rootPane.setStyle(BG_COLOR);
        
        // -------------------------------------------
        // --- Top (Top Container) ---
        createTopContainer("TheMealDB");
        rootPane.setTop(topContainer);
        
        // -------------------------------------------
        // --- Center (Meals Table) ---
        createMealTableView();
        rootPane.setCenter(mealTableView);

        // --- Right (Details) ---
        createDetailsBox();
        rootPane.setRight(detailsBox);

        // Events
        searchByIngredientBtn.setOnMouseClicked(this);
        searchMealBtn.setOnMouseClicked(this);
        randomMealBtn.setOnMouseClicked(this);
        addToFavoritesBtn.setOnMouseClicked(this);
        addToCookedBtn.setOnMouseClicked(this);
        showDetailsBtn.setOnMouseClicked(this);
        backBtn.setOnMouseClicked(this);
    }
    
    /**
     * The createTopContainer method builds the top container. It contains almost
     * all of the buttons, fields and labels of the app (already described in the class
     * javadoc).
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
        titleLbl.setTextFill(Color.web("#2F4F4F")); // Dark Slate Gray 

        topControls = new FlowPane();
        topControls.setHgap(15);
        topControls.setVgap(10);
        topControls.setAlignment(Pos.CENTER);

        backBtn = new Button("<- Back");
        backBtn.setStyle(GRAY_GREEN_BTN);
    	
        searchLbl = new Label("Search:");
        searchLbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        searchLbl.setStyle("-fx-text-fill :#556B2F;");
        
        paramField = new TextField();
        paramField.setPromptText("e.g. Avocado");
        paramField.setPrefWidth(220);
        paramField.setStyle(TEXT_FIELD_STYLE);

        searchByIngredientBtn = new Button("By Ingredient");
        searchByIngredientBtn.setStyle(OLIVE_BTN);

        searchMealBtn = new Button("By Name");
        searchMealBtn.setStyle(OLIVE_BTN);

        randomMealBtn = new Button("Random Meal");
        randomMealBtn.setStyle(LIGHT_OLIVE_BTN);
        
        addToFavoritesBtn = new Button("Add To Favorites");
        addToFavoritesBtn.setStyle(OLIVE_BTN);
     
        
        addToCookedBtn = new Button("Add To Cooked");
        addToCookedBtn.setStyle(OLIVE_BTN);
        

        topControls.getChildren().addAll(backBtn, searchLbl, paramField, searchMealBtn,
        		searchByIngredientBtn, randomMealBtn, addToFavoritesBtn,
        		addToCookedBtn);
        
        topContainer.getChildren().addAll(titleLbl, topControls);
    }

    @Override
    public void handle(MouseEvent event) {
        if (event.getSource() == backBtn) {
        	// Change scene back to Main Scene
            App.primaryStage.setTitle("Meal Lab Main");
            App.primaryStage.setScene(App.mainScene);
        }
        else if (event.getSource() == searchByIngredientBtn) {
            performSearch(true);
        }
        else if (event.getSource() == searchMealBtn) {
            performSearch(false);
        }
        else if (event.getSource() == randomMealBtn) {
            showRandomMeal();        
        }
        else if (event.getSource() == addToFavoritesBtn) {
            super.addToFavorites();
        }
        else if (event.getSource() == addToCookedBtn) {
            super.addToCooked();
        }
        else if (event.getSource() == showDetailsBtn) {
            super.showDetails();
        }
    }

    private void performSearch(boolean byIngredient) {
    	
    	// 1. Get the query from the search field and remove any spaces at the start
    	//	  and at the end
        String query = paramField.getText().trim();
        
        if (query.isEmpty()) {
            showError("Input Error", "Please enter a search term.");
            return;
        }
        
        try {
        	// 2. Call the searchByIngredient or searchByName methods from the meallab-api
        	//	  according to the value of byIngredient and store the results in the
        	//    results variable
            List<MealInfo> results;
            if (byIngredient) {
                results = mas.searchByIngredient(query);
            } else {
                results = mas.searchByName(query);
            }

            // 3. Clear the table before adding new meals in the table
            mealTableView.getItems().clear();
            
            if (results.isEmpty()) {
                showInfo("No Results", "No meals found for: " + query);
            } else {
            	// 4. Add the new meals from the results to the table
                mealTableView.getItems().addAll(results);
            }
        } catch (MealLabAPIException e) {
            showError("API Error", e.getMessage());
        }
    }
    
    private void showRandomMeal() {
    	
    	try {
    		// 1. Call the getRandomMealDetails method from the meallab-api and store
    		//	  the result in the randomMeal variable
            MealDetails randomMeal = mas.getRandomMealDetails();
            
            // 2. Keep some fields from the randomMeal variable to show them in the table
            MealInfo info = new MealInfo(
                randomMeal.getIdMeal(), 
                randomMeal.getStrMeal(), 
                randomMeal.getStrMealThumb()
            );

            // 3. Clear the table before adding new meals in the table
            mealTableView.getItems().clear();
            
            // 4. Add the new meal from the info to the table
            mealTableView.getItems().add(info);
            showMealDetailsInUI(randomMeal);

        } catch (MealLabAPIException e) {
            showError("API Error", e.getMessage());
        }
    }
}