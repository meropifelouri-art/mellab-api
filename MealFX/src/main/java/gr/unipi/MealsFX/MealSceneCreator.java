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

public class MealSceneCreator extends OtherSceneCreator {

	Label searchLbl;
	TextField paramField;
    Button searchByIngredientBtn, searchMealBtn, randomMealBtn;
    Button addToFavoritesBtn, addToCookedBtn;

    public MealSceneCreator() {
    	
    	rootPane = new BorderPane();
        rootPane.setPadding(new Insets(20));
        rootPane.setStyle(BG_COLOR);

        createTopContainer("TheMealDB");
        
        rootPane.setTop(topContainer);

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
    
    protected void createTopContainer(String title) {
    	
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
        searchLbl.setStyle("-fx -text -fill :#556B2F;");
        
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
            try {
                MealDetails randomMeal = mas.getRandomMealDetails();
                MealInfo info = new MealInfo(
                    randomMeal.getIdMeal(), 
                    randomMeal.getStrMeal(), 
                    randomMeal.getStrMealThumb()
                );

          
                mealTableView.getItems().clear();
                
              
                mealTableView.getItems().add(info);
                showMealDetailsInUI(randomMeal);

            } catch (MealLabAPIException e) {
                showError("API Error", e.getMessage());
            }
        
        }
     // --- ΕΔΩ ΕΙΝΑΙ Η ΑΛΛΑΓΗ ΓΙΑ TA FAVORITES ---
        else if (event.getSource() == addToFavoritesBtn) {
            // 1. Βλέπουμε τι έχει επιλέξει ο χρήστης στον πίνακα
            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
            
            if (selected != null) {
                try {
                    // 2. ΚΑΤΕΒΑΣΜΑ: Φέρνουμε τα πλήρη στοιχεία από το API τώρα!
                    MealDetails details = mas.getMealDetailsById(selected.getIdMeal());
                    
                    // 3. ΕΜΦΑΝΙΣΗ: Τα δείχνουμε και δεξιά (καλό UX)
                    showMealDetailsInUI(details);
                    
                    // 4. ΑΠΟΘΗΚΕΥΣΗ: Στέλνουμε στον Manager
                    MealDataManager.addToFavorites(details);
                    
                    showInfo("Success", "Added to Favorites!");
                } catch (MealLabAPIException e) {
                    showError("API Error", "Could not fetch details: " + e.getMessage());
                }
            } else {
                showError("Selection Error", "Please select a meal from the table first.");
            }
        }
        // --- ΕΔΩ ΕΙΝΑΙ Η ΑΛΛΑΓΗ ΓΙΑ TA COOKED ---
        else if (event.getSource() == addToCookedBtn) {
            // 1. Βλέπουμε τι έχει επιλέξει ο χρήστης
            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
            
            if (selected != null) {
                try {
                    // 2. ΚΑΤΕΒΑΣΜΑ
                    MealDetails details = mas.getMealDetailsById(selected.getIdMeal());
                    
                    // 3. ΕΜΦΑΝΙΣΗ
                    showMealDetailsInUI(details);
                    
                    // 4. ΑΠΟΘΗΚΕΥΣΗ
                    MealDataManager.addToCooked(details);
                    
                    showInfo("Success", "Marked as Cooked!");
                } catch (MealLabAPIException e) {
                    showError("API Error", "Could not fetch details: " + e.getMessage());
                }
            } else {
                showError("Selection Error", "Please select a meal from the table first.");
            }
        }
        // -------------------------------------------
        
        else if (event.getSource() == showDetailsBtn) {
            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showError("Selection Error", "Please select a meal from the list first!");
                return;
            }
            try {
                MealDetails details = mas.getMealDetailsById(selected.getIdMeal());
                showMealDetailsInUI(details);
            } catch (MealLabAPIException e) {
                showError("API Error", e.getMessage());
            }
        }
    }

    private void performSearch(boolean byIngredient) {
        String query = paramField.getText().trim();
        if (query.isEmpty()) {
            showError("Input Error", "Please enter a search term.");
            return;
        }
        try {
            List<MealInfo> results;
            if (byIngredient) {
                results = mas.searchByIngredient(query);
            } else {
                results = mas.searchByName(query);
            }

            mealTableView.getItems().clear();
            if (results.isEmpty()) {
                showInfo("No Results", "No meals found for: " + query);
            } else {
                mealTableView.getItems().addAll(results);
            }
        } catch (MealLabAPIException e) {
            showError("API Error", e.getMessage());
        }
    }
    
    private void showInfo(String title, String content) {
        Alert a = new Alert(AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.show();
    }
}