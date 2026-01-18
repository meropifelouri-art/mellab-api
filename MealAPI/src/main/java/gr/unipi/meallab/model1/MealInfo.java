package gr.unipi.meallab.model1;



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