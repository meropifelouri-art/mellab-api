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

public class FavoriteSceneCreator extends OtherSceneCreator {
	
    Button addToCookedBtn;

    public FavoriteSceneCreator() {
    	
    	
    	

       
        
        
      
        rootPane = new BorderPane();
    	rootPane.setPadding(new Insets(20));
    	rootPane.setStyle(BG_COLOR);
  	    createTopContainer("Favorite - TheMealDB");
    	
        rootPane.setTop(topContainer);
        
        createMealTableView();
        
        // --- ΠΡΟΣΘΗΚΗ: ΓΕΜΙΣΜΑ ΠΙΝΑΚΑ ---
        // 1. Καθαρίζουμε τον πίνακα για σιγουριά
        mealTableView.getItems().clear();
        
        // 2. Παίρνουμε τη λίστα από την "Αποθήκη" (MealDataManager)
        List<MealDetails> favs = MealDataManager.getFavorites();
        
        // 3. Debugging: Τυπώνουμε στην κονσόλα για να δούμε αν έχει δεδομένα
        System.out.println("Loading Favorites... Found: " + favs.size());

        // 4. Μετατρέπουμε κάθε MealDetails σε MealInfo και το βάζουμε στον πίνακα
        for (MealDetails m : favs) {
            MealInfo info = new MealInfo(m.getIdMeal(), m.getStrMeal(), m.getStrMealThumb());
            mealTableView.getItems().add(info);
        }
        // --------------------------------
        
        
        
        
        
        rootPane.setCenter(mealTableView);
        
        // --- Right (Details) ---
        createDetailsBox();
        rootPane.setRight(detailsBox);

        // Events
        /*
         * *** Den xreiazontai ***
        
        searchByIngredientBtn.setOnMouseClicked(this);
        searchMealBtn.setOnMouseClicked(this);
        randomMealBtn.setOnMouseClicked(this);
        */
        removeFromFavoritesBtn.setOnMouseClicked(this);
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

        /*
         * *** Den xreiazontai ***
        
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
        */
        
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
            App.primaryStage.setTitle("Meal Lab Main");
            App.primaryStage.setScene(App.mainScene);
        }
        else if (event.getSource() == removeFromFavoritesBtn) {
        	// 1. Βρίσκουμε ποιο φαγητό είναι επιλεγμένο στον πίνακα
            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
            
            if (selected != null) {
                // 2. Το σβήνουμε από τον πίνακα (για να φύγει από τα μάτια μας)
                mealTableView.getItems().remove(selected);
                
                // 3. Το σβήνουμε από το JSON αρχείο μέσω του Manager
                MealDataManager.removeFromFavoritesById(selected.getIdMeal());
                
                // 4. (Προαιρετικό) Αν δεξιά βλέπαμε τις λεπτομέρειες αυτού του φαγητού, τις καθαρίζουμε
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

}
