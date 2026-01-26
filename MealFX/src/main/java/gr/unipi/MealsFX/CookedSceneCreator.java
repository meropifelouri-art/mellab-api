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

public class CookedSceneCreator extends OtherSceneCreator {
	
    Button addToFavoritesBtn;

    public CookedSceneCreator() {
    	
        
    	rootPane = new BorderPane();
    	rootPane.setPadding(new Insets(20));
    	rootPane.setStyle(BG_COLOR);
    	
    	createTopContainer("Cooked - TheMealDB");
        rootPane.setTop(topContainer);
        
        createMealTableView();
        rootPane.setCenter(mealTableView);
     // --- ΤΟ ΚΟΜΜΑΤΙ ΠΟΥ ΕΛΕΙΠΕ ΓΙΑ ΤΑ COOKED ---
        mealTableView.getItems().clear();
        
        // 1. Παίρνουμε τη λίστα Cooked από τον Manager
        java.util.List<gr.unipi.meallab.model1.MealDetails> cookedList = MealDataManager.getCooked();
        
        System.out.println("DEBUG: Cooked list size: " + cookedList.size()); // Για να το δεις στην κονσόλα
        
        // 2. Γεμίζουμε τον πίνακα
        for (gr.unipi.meallab.model1.MealDetails m : cookedList) {
            gr.unipi.meallab.model1.MealInfo info = new gr.unipi.meallab.model1.MealInfo(
                m.getIdMeal(), m.getStrMeal(), m.getStrMealThumb()
            );
            mealTableView.getItems().add(info);
        }
        // -------------------------------------------
        // --- Right (Details) ---
        createDetailsBox();
        rootPane.setRight(detailsBox);

        // Events
        addToFavoritesBtn.setOnMouseClicked(this);
        removeFromCookedBtn.setOnMouseClicked(this);
        showDetailsBtn.setOnMouseClicked(this);
        backBtn.setOnMouseClicked(this);
    }

	@Override
	public void handle(MouseEvent event) {
		
		if (event.getSource() == backBtn) {
            App.primaryStage.setTitle("Meal Lab Main");
            App.primaryStage.setScene(App.mainScene);
        }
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
      
        else if (event.getSource() == removeFromCookedBtn) {
        	// 1. Βρίσκουμε ποιο φαγητό είναι επιλεγμένο
            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
            
            if (selected != null) {
                // 2. Αφαίρεση από τον πίνακα
                mealTableView.getItems().remove(selected);
                
                // 3. Αφαίρεση από το JSON αρχείο
                MealDataManager.removeFromCookedById(selected.getIdMeal());
                
                // 4. Καθαρισμός λεπτομερειών αν χρειάζεται
                if (currentDisplayedMeal != null && currentDisplayedMeal.getIdMeal().equals(selected.getIdMeal())) {
                    detailsArea.clear();
                    mealImageView.setImage(null);
                    currentDisplayedMeal = null;
                }
                
                System.out.println("Removed from Cooked: " + selected.getStrMeal());
            } else {
                showError("Selection Error", "Please select a meal to remove.");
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

	@Override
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
        
        addToFavoritesBtn = new Button("Add To Favorites");
        addToFavoritesBtn.setStyle(OLIVE_BTN);
        
        removeFromCookedBtn = new Button("Remove From Cooked");
        removeFromCookedBtn.setStyle(OLIVE_BTN);

        topControls.getChildren().addAll(backBtn, addToFavoritesBtn, removeFromCookedBtn);
        
        topContainer.getChildren().addAll(titleLbl, topControls);
	}

}
