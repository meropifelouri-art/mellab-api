package gr.unipi.meallab.services;


public final class MealAPI {
	
	private MealAPI() {}
	
	public static MealAPIService getMealAPIService() {
		return new MealAPIService("https://www.themealdb.com/api/json/v1/1/");
		
		
	}

}
