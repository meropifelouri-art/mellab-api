package gr.unipi.meallab.model1;


/**
 * MealInfo class holds the necessary information for displaying the meal on the
 * meal table view. It is the same for the Meals scene, the Favorite scene and the
 * Cooked scene.
 * 
 * (Used when searching by name or ingredient in the API and when adding to favorites,
 * removing from favorites, adding to cooked and removing from cooked.)
 */
public class MealInfo {
	
	    private final String idMeal;
	    private final String strMeal; 
	 	private final String strMealThumb;
	 
	    
	     
	  
	    public MealInfo(String idMeal, String strMeal, String strMealThumb) { 
	                   
	    	
	        this.idMeal = idMeal;
	        this.strMeal = strMeal;
	      	this.strMealThumb = strMealThumb;
	       
	    }


		public String getIdMeal() {
			return idMeal;
		}


		public String getStrMeal() {
			return strMeal;
		}


		public String getStrMealThumb() {
			return strMealThumb;
		}


		@Override
		public String toString() {
			return "MealInfo [idMeal=" + idMeal + ", strMeal=" + strMeal + ", strMealThumb=" + strMealThumb + "]";
		}

	    
}