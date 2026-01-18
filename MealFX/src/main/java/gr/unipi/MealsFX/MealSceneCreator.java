package gr.unipi.MealsFX;



import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;

public class MealSceneCreator {
	int width , height;
	GridPane rootGridPane, inputFieldsPane;
	FlowPane buttonFlowPane;
	Button searchByIngredientBtn,searchMealBtn, backBtn;
	
	Label textLbl;
	TextField paramField;
	
	TableView<MealInfo> mealTableView;
	
	public MealSceneCreator(int width, int height) {
		this.width=width;
		this.height=height; 
	rootGridPane=new GridPane();
	inputFieldsPane=new GridPane();
	buttonFlowPane=new FlowPane();
	
	textLbl=new Label("Parameter:");
	paramField=new TextField();
	
	searchByIngredientBtn=new Button("Search Meals By Ingredient");
	searchMealBtn=new Button("Search For Meal");
	backBtn=new Button("Go Back");
	
	
	mealTableView=new TableView<MealInfo>();
	
	TableColumn<MealInfo, String> idMealColumn=new TableColumn<>("Meal id");
	idMealColumn.setCellValueFactory(new PropertyValueFactory<>("idmeal"));
	mealTableView.getColumns().add(idMealColumn);
	

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	{
	

	buttonFlowPane.getChildren().add(searchByIngredientBtn);
	buttonFlowPane.getChildren().add(searchMealBtn);
	
	buttonFlowPane.setHgap(10);
	buttonFlowPane.setAlignment(Pos.CENTER);
	
	inputFieldsPane.add(textLbl, 0, 0);
	inputFieldsPane.add(paramField, 1, 0);
	inputFieldsPane.setHgap(10);
	
	rootGridPane.add(mealTableView,0, 0);
	rootGridPane.add(inputFieldsPane,1, 0);
	rootGridPane.add(buttonFlowPane,0, 1);
	rootGridPane.add(backBtn,1,1);
	
	
}
	Scene createScene() {
		Scene s= new Scene(rootGridPane, width, height);
		return s;
	
		
	}
	
	
}