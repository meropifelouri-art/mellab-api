package gr.unipi.MealsFX;

import java.util.List;

import gr.unipi.meallab.exception.MealLabAPIException;
import gr.unipi.meallab.model.themealdb.Meals;
import gr.unipi.meallab.model1.MealInfo;
import gr.unipi.meallab.services.MealAPIService;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;

public class MealSceneCreator implements EventHandler<MouseEvent>{
	
	
	
	GridPane rootGridPane, inputFieldsPane;
	FlowPane buttonFlowPane;
	Button searchByIngredientBtn, searchMealBtn, randomMealBtn, showDetailsBtn, backBtn;
	
	Label textLbl;
	TextField paramField;
	
	TableView<MealInfo> mealTableView;
	
	TextArea detailsArea;
    ImageView mealImageView;
    
    MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");
    
	public MealSceneCreator() {
		
	rootGridPane=new GridPane();
	inputFieldsPane=new GridPane();
	buttonFlowPane=new FlowPane();
	
	textLbl=new Label("Parameter:");
	paramField=new TextField();
	
	searchByIngredientBtn = new Button("Search Meals By Ingredient");
    searchMealBtn = new Button("Search For Meal");
    randomMealBtn = new Button("Random Meal");
    showDetailsBtn = new Button("Show Details");
    backBtn = new Button("Go Back");
	
	
	
    searchByIngredientBtn.setOnMouseClicked(this);
    searchMealBtn.setOnMouseClicked(this);
    randomMealBtn.setOnMouseClicked(this);
    showDetailsBtn.setOnMouseClicked(this);
    backBtn.setOnMouseClicked(this);
    
    
    
		
	mealTableView=new TableView<MealInfo>();
	
	TableColumn<MealInfo, String> idMealColumn=new TableColumn<>("Meal id");
	idMealColumn.setCellValueFactory(new PropertyValueFactory<>("idMeal"));
	mealTableView.getColumns().add(idMealColumn);
	
	TableColumn<MealInfo, String> strMealColumn=new TableColumn<>("Meal Name");
	strMealColumn.setCellValueFactory(new PropertyValueFactory<>("strMeal"));
	mealTableView.getColumns().add(strMealColumn);
	
	TableColumn<MealInfo, String> strMealThumbColumn=new TableColumn<>("Meal Photo");
	strMealThumbColumn.setCellValueFactory(new PropertyValueFactory<>("strMealThumb"));
	mealTableView.getColumns().add(strMealThumbColumn);
			
	
	//
	
	mealImageView = new ImageView();
    mealImageView.setFitWidth(220);
    mealImageView.setPreserveRatio(true);

    detailsArea = new TextArea();
    detailsArea.setWrapText(true);
    detailsArea.setEditable(false);
    detailsArea.setPrefRowCount(12);
    
 // Layout
    buttonFlowPane.getChildren().addAll(searchByIngredientBtn, searchMealBtn, randomMealBtn, showDetailsBtn);
    buttonFlowPane.setHgap(10);
    buttonFlowPane.setAlignment(Pos.CENTER);

    inputFieldsPane.add(textLbl, 0, 0);
    inputFieldsPane.add(paramField, 1, 0);
    inputFieldsPane.setHgap(10);

    rootGridPane.setHgap(10);
    rootGridPane.setVgap(10);

    // 0,0 table   1,0 input
    rootGridPane.add(mealTableView, 0, 0);
    rootGridPane.add(inputFieldsPane, 1, 0);

    // 0,1 buttons (span 2 cols)
    rootGridPane.add(buttonFlowPane, 0, 1, 2, 1);

    // 0,2 image + details
    rootGridPane.add(mealImageView, 0, 2);
    rootGridPane.add(detailsArea, 1, 2);

    // 1,3 back
    rootGridPane.add(backBtn, 1, 3);
	}
	Scene createScene() {
		Scene s= new Scene(rootGridPane,900,520);
		return s;
	
		
	}
	@Override
	public void handle(MouseEvent event) {
        if(event.getSource()==backBtn){
        	App.primaryStage.setTitle("MainFX Window"); 
		      App.primaryStage.setScene(App.mainScene);
		}
		
		else if (event.getSource()==searchByIngredientBtn) {
			
				try {
			
		        List<MealInfo> mealList= mas.searchByIngredient(paramField.getText());
		        List<MealInfo> items= mealTableView.getItems();
		        items.clear();
		        
		        for(MealInfo meals:mealList) {
		        	items.add(meals);
		        }
		        
			 }catch(MealLabAPIException e) {
				 Alert a =new Alert(AlertType.ERROR);
					a.setTitle("Error calling Movie API");
					a.setContentText(e.getMessage());
					a.show();
			 }
		}
        
		else if (event.getSource() == searchMealBtn) {

            try {
                List<MealInfo> mealList = mas.searchByName(paramField.getText());
                List<MealInfo> items = mealTableView.getItems();
                items.clear();

                for (MealInfo meals : mealList) {
                    items.add(meals);
                }

            } catch (MealLabAPIException e) {
                Alert a = new Alert(AlertType.ERROR);
                a.setTitle("Error calling Meal API");
                a.setContentText(e.getMessage());
                a.show();
            }
        }

        else if (event.getSource() == randomMealBtn) {

            try {
                // λεπτομέρειες (Meals)
                Meals full = mas.getRandomMeal();
                showMealDetails(full);

            } catch (MealLabAPIException e) {
                Alert a = new Alert(AlertType.ERROR);
                a.setTitle("Error calling Meal API");
                a.setContentText(e.getMessage());
                a.show();
            }
        }

        else if (event.getSource() == showDetailsBtn) {

            MealInfo selected = mealTableView.getSelectionModel().getSelectedItem();
            if (selected == null) return;

            try {
                // “Λήψη Λεπτομερειών”Meal για επιλεγμένη συνταγή
                Meals full = mas.lookupMealById(selected.getIdMeal());
                showMealDetails(full);

            } catch (MealLabAPIException e) {
                Alert a = new Alert(AlertType.ERROR);
                a.setTitle("Error calling Meal API");
                a.setContentText(e.getMessage());
                a.show();
            
        }
       
        
    }
    }
	}

		
	
	