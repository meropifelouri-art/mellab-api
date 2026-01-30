package gr.unipi.MealsFX;

import gr.unipi.meallab.exception.MealLabAPIException;
import gr.unipi.meallab.model1.MealDetails;
import gr.unipi.meallab.model1.MealInfo;
import gr.unipi.meallab.services.MealAPIService;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.DropShadow;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Callback;

/**
 * The OtherSceneCreator abstract class is a superclass of the MealSceneCreator, the
 * FavoriteSceneCreator and the CookedSceneCreator classes. It keeps the common buttons
 * showDetailsBtn, backBtn, removeFromFavoritesBtn and removeFromCookedBtn of the three classes.
 * It also keeps the common JavaFX elements of the three classes, the MealAPIService object
 * and some CSS strings. It implements the EventHandler<MouseEvent> interface.
 */
public abstract class OtherSceneCreator implements EventHandler<MouseEvent> {
	
	BorderPane rootPane;
    VBox topContainer;
    FlowPane topControls;
    VBox detailsBox;

    Label titleLbl;
    Button showDetailsBtn, backBtn, removeFromFavoritesBtn, removeFromCookedBtn;
    protected MealDetails currentDisplayedMeal;
    TableView<MealInfo> mealTableView;
    TextArea detailsArea;
    ImageView mealImageView;

    MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");

    String BG_COLOR = "-fx-background-color: #FFFFF0;"; // Ivory
 
    String OLIVE_BTN = "-fx-background-color: #556B2F; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20; -fx-cursor: hand;";
    
    String LIGHT_OLIVE_BTN = "-fx-background-color: #6B8E23; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20; -fx-cursor: hand;";
    
    String GRAY_GREEN_BTN = "-fx-background-color: #8FBC8F; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20; -fx-cursor: hand;";
    
    String TEXT_FIELD_STYLE = "-fx-background-radius: 15; -fx-border-color: #556B2F; -fx-border-radius: 15; -fx-padding: 5;";

    public OtherSceneCreator() {}
	
    protected abstract void createTopContainer(String title);
    
    public abstract void handle(MouseEvent event);

    Scene createScene() {
		return new Scene(rootPane, 1100, 700);
	}
    
    /**
     * Creates and configures the Meals TableView.
     * Includes special handling for rendering images inside table cells.
     */
	protected void createMealTableView() {
    	
    	mealTableView = new TableView<>();
        mealTableView.setFixedCellSize(80);
    
        mealTableView.setStyle("-fx-background-color: white; -fx-border-color: #556B2F; -fx-border-width: 6px;");
        
        TableColumn<MealInfo, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idMeal"));
        idCol.setPrefWidth(80);
        idCol.setStyle("-fx-alignment: CENTER; -fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2F4F4F;");
        
        TableColumn<MealInfo, String> imageCol = new TableColumn<>("Photo");
        imageCol.setCellValueFactory(new PropertyValueFactory<>("strMealThumb"));
        imageCol.setPrefWidth(120);
        imageCol.setStyle("-fx-alignment: CENTER;");
        
     // Custom logic to display an ImageView instead of a URL string
        imageCol.setCellFactory(new Callback<TableColumn<MealInfo, String>, TableCell<MealInfo, String>>() {
            @Override
            public TableCell<MealInfo, String> call(TableColumn<MealInfo, String> param) {
                return new TableCell<MealInfo, String>() {
                     ImageView imageView = new ImageView();
                    @Override
                    protected void updateItem(String url, boolean empty) {
                        super.updateItem(url, empty);
                        if (empty || url == null) {
                            setGraphic(null);
                        } else {
                        	// Load image (background loading = true) to prevent UI freezing
                            imageView.setImage(new Image(url, true)); 
                            imageView.setFitHeight(40); 
                            imageView.setPreserveRatio(true);
                            mealImageView.setFitWidth(300);
                         // Clip the image to have rounded corners
                            javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle(
                                imageView.getFitHeight(), imageView.getFitHeight()
                            );
                            clip.setArcWidth(15);
                            clip.setArcHeight(15);
                            imageView.setClip(clip);
                            
                            setGraphic(imageView);
                        }
                    }
                };
            }
        });

        TableColumn<MealInfo, String> nameCol = new TableColumn<>("Meal Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("strMeal"));
        nameCol.setPrefWidth(220);
        nameCol.setStyle("-fx-alignment: CENTER; -fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2F4F4F;");

        mealTableView.getColumns().addAll(idCol, imageCol, nameCol);
        
        //three columns instead of four
        mealTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }
	
	/**
     * Creates the right-side VBox containing the meal image, 
     * the "Show Full Details" button, and the details text area.
     */
	protected void createDetailsBox() {
    	
    	detailsBox = new VBox(15);
        detailsBox.setPadding(new Insets(0, 0, 0, 15));
        detailsBox.setAlignment(Pos.TOP_CENTER);
        detailsBox.setPrefWidth(430);

        showDetailsBtn = new Button("Show Full Details");
        showDetailsBtn.setStyle(OLIVE_BTN);
        showDetailsBtn.setPrefWidth(200);
        showDetailsBtn.setEffect(new DropShadow(5, Color.GRAY));

        mealImageView = new ImageView();
        mealImageView.setFitWidth(280);
        mealImageView.setPreserveRatio(true);
        
        // Drop shadow effect for the image
        mealImageView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");

        detailsArea = new TextArea();
        detailsArea.setWrapText(true);
        detailsArea.setEditable(false);
        detailsArea.setPromptText("Select a meal to see details...");
        detailsArea.setPrefHeight(400);
       
        detailsArea.setStyle("-fx-control-inner-background: #fdf5e6; -fx-font-family: 'Segoe UI'; -fx-text-fill: #2F4F4F;"); 

        detailsBox.getChildren().addAll(showDetailsBtn, mealImageView, detailsArea);
    }
	
	/**
     * Displays the data of a MealDetails object in the UI (Right Pane).
     * Formats ingredients and instructions into a readable string.
     * * @param m The MealDetails object containing full meal information
     */
	protected void showMealDetailsInUI(MealDetails m) {
		
		try {
			this.currentDisplayedMeal = m;
            if (m.getStrMealThumb() != null && !m.getStrMealThumb().isEmpty()) {
                Image img = new Image(m.getStrMealThumb(), true);
                mealImageView.setImage(img);
            } else {
                mealImageView.setImage(null);
            }
        } catch (Exception e) {
            System.err.println("Image load failed: " + e.getMessage());
        }
		
		// Build the display string using StringBuilder for performance
        StringBuilder sb = new StringBuilder();
        sb.append("NAME: ").append(m.getStrMeal()).append("\n");
        sb.append("CATEGORY: ").append(m.getStrCategory()).append("\n");
        sb.append("AREA: ").append(m.getStrArea()).append("\n\n");
        
        sb.append("--- INGREDIENTS ---\n");
        for (String line : m.getIngredientsWithMeasures()) {
            sb.append("• ").append(line).append("\n");
        }
        sb.append("\n--- INSTRUCTIONS ---\n");
        sb.append(m.getStrInstructions());

        detailsArea.setText(sb.toString());
        detailsArea.setScrollTop(0);
	}
	
	/**
     * Logic to add the selected meal to Favorites.
     * Fetches full details from API and saves via Manager.
     */
	protected void addToFavorites() {
		
		// 1. Get user selection from table
        MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
        
        if (selected != null) {
            try {
                // 2. Get full details from the API
                MealDetails details = mas.getMealDetailsById(selected.getIdMeal());
                
                // 3.  Show details in the UI (Good UX)
                showMealDetailsInUI(details);
                
                // 4. Pass to the Data Manager
                MealDataManager.addToFavorites(details);
                
                showInfo("Success", "Added to Favorites!");
            } catch (MealLabAPIException e) {
                showError("API Error", "Could not fetch details: " + e.getMessage());
            }
        } else {
            showError("Selection Error", "Please select a meal from the table first.");
        }
	}
	
	/**
     * Logic to add the selected meal to Cooked History.
     */
	protected void addToCooked() {
		
		// 1. Get user selection
        MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
        
        if (selected != null) {
            try {
                // 2. FETCH Details
                MealDetails details = mas.getMealDetailsById(selected.getIdMeal());
                
                // 3. DISPLAY Details
                showMealDetailsInUI(details);
                
                // 4. SAVE Details
                MealDataManager.addToCooked(details);
                
                showInfo("Success", "Marked as Cooked!");
            } catch (MealLabAPIException e) {
                showError("API Error", "Could not fetch details: " + e.getMessage());
            }
        } else {
            showError("Selection Error", "Please select a meal from the table first.");
        }
	}
	
	/**
     * Helper method to show full details when the corresponding button is clicked.
     */
	protected void showDetails() {
		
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
	
	// Helper method to display Error Alerts
	protected void showError(String title, String content) {
        Alert a = new Alert(AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.show();
    }
	
	// Helper method to display Information Alerts
	protected void showInfo(String title, String content) {
        Alert a = new Alert(AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.show();
    }
}
