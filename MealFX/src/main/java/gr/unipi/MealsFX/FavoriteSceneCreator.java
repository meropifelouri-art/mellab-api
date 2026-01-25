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

public class FavoriteSceneCreator implements EventHandler<MouseEvent> {
	
	BorderPane rootPane;
    VBox topContainer;
    FlowPane topControls;
    VBox detailsBox;

    Label titleLbl, searchLbl;
    TextField paramField;
    Button searchByIngredientBtn, searchMealBtn, randomMealBtn, showDetailsBtn, backBtn;
    Button removeFromFavoritesBtn, addToCookedBtn, removeFromCookedBtn;
    
    TableView<MealInfo> mealTableView;
    TextArea detailsArea;
    ImageView mealImageView;

    MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");

    String BG_COLOR = "-fx-background-color: #FFFFF0;"; // Ivory (ζαχαριιι)    
 
    String OLIVE_BTN = "-fx-background-color: #556B2F; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20; -fx-cursor: hand;";
    
    String LIGHT_OLIVE_BTN = "-fx-background-color: #6B8E23; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20; -fx-cursor: hand;";
    
    String GRAY_GREEN_BTN = "-fx-background-color: #8FBC8F; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20; -fx-cursor: hand;";
    
    String TEXT_FIELD_STYLE = "-fx-background-radius: 15; -fx-border-color: #556B2F; -fx-border-radius: 15; -fx-padding: 5;";

    public FavoriteSceneCreator() {
    	
    	rootPane = new BorderPane();
    	rootPane.setPadding(new Insets(20));
    	rootPane.setStyle(BG_COLOR);
    	
    	topContainer = new VBox(15);
    	topContainer.setAlignment(Pos.CENTER);
    	topContainer.setPadding(new Insets(0, 0, 20, 0));
    	
    	titleLbl = new Label("Favorite - TheMealDB");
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
        
        removeFromCookedBtn = new Button("Remove From Cooked");
        removeFromCookedBtn.setStyle(OLIVE_BTN);

        topControls.getChildren().addAll(backBtn, removeFromFavoritesBtn, addToCookedBtn,
        		removeFromCookedBtn);
        
        topContainer.getChildren().addAll(titleLbl, topControls);
        rootPane.setTop(topContainer);
        
        mealTableView = new TableView<>();
        mealTableView.setFixedCellSize(80);
    
        mealTableView.setStyle("-fx-background-color: white; -fx-border-color: #556B2F; -fx-border-width: 6px;");
        
        TableColumn<MealInfo, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idMeal"));
        idCol.setPrefWidth(60);
        
        TableColumn<MealInfo, String> imageCol = new TableColumn<>("Photo");
        imageCol.setCellValueFactory(new PropertyValueFactory<>("strMealThumb"));
        imageCol.setPrefWidth(120);

        imageCol.setCellFactory(new Callback<TableColumn<MealInfo, String>, TableCell<MealInfo, String>>() {
            @Override
            public TableCell<MealInfo, String> call(TableColumn<MealInfo, String> param) {
                return new TableCell<MealInfo, String>() {
                    final ImageView imageView = new ImageView();
                    @Override
                    protected void updateItem(String url, boolean empty) {
                        super.updateItem(url, empty);
                        if (empty || url == null) {
                            setGraphic(null);
                        } else {
                            imageView.setImage(new Image(url, true)); 
                            imageView.setFitHeight(70); 
                            imageView.setPreserveRatio(true);
                            
                            // Στρογγυλεμeνες aκρες, αλλα δεν μ αρεσει τλκ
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
        rootPane.setCenter(mealTableView);
        
        // --- Right (Details) ---
        detailsBox = new VBox(15);
        detailsBox.setPadding(new Insets(0, 0, 0, 20));
        detailsBox.setAlignment(Pos.TOP_CENTER);
        detailsBox.setPrefWidth(350);

        showDetailsBtn = new Button("Show Full Details");
        showDetailsBtn.setStyle(OLIVE_BTN);
        showDetailsBtn.setPrefWidth(200);
        showDetailsBtn.setEffect(new DropShadow(5, Color.GRAY));

        mealImageView = new ImageView();
        mealImageView.setFitWidth(280);
        mealImageView.setPreserveRatio(true);

        mealImageView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");

        detailsArea = new TextArea();
        detailsArea.setWrapText(true);
        detailsArea.setEditable(false);
        detailsArea.setPromptText("Select a meal to see details...");
        detailsArea.setPrefHeight(400);
       
        detailsArea.setStyle("-fx-control-inner-background: #F5F5DC; -fx-font-family: 'Consolas'; -fx-text-fill: #333333;"); 

        detailsBox.getChildren().addAll(showDetailsBtn, mealImageView, detailsArea);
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
        removeFromCookedBtn.setOnMouseClicked(this);
        showDetailsBtn.setOnMouseClicked(this);
        backBtn.setOnMouseClicked(this);
    }
    
    Scene createScene() {
        return new Scene(rootPane, 1100, 700);
    }
    
	@Override
	public void handle(MouseEvent event) {
		
		if (event.getSource() == backBtn) {
            App.primaryStage.setTitle("Meal Lab Main");
            App.primaryStage.setScene(App.mainScene);
        }
        else if (event.getSource() == removeFromFavoritesBtn) {
        	System.out.println("Removed from favorites test");
        }
        else if (event.getSource() == addToCookedBtn) {
        	System.out.println("Added to cooked test");
        }
        else if (event.getSource() == removeFromCookedBtn) {
        	System.out.println("Removed from cooked test");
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
	
	private void showMealDetailsInUI(MealDetails m) {
        try {
            if (m.getStrMealThumb() != null && !m.getStrMealThumb().isEmpty()) {
                Image img = new Image(m.getStrMealThumb(), true);
                mealImageView.setImage(img);
            } else {
                mealImageView.setImage(null);
            }
        } catch (Exception e) {
            System.err.println("Image load failed: " + e.getMessage());
        }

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
	
	private void showError(String title, String content) {
        Alert a = new Alert(AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.show();
    }

}
