package gr.unipi.meallab.services;

/**
 * MealAPI class returns a MealAPIService object to use the API service on the
 * TheMealDB API.
 */
public final class MealAPI {
	
	private MealAPI() {}
	
	public static MealAPIService getMealAPIService() {
		return new MealAPIService("https://www.themealdb.com/api/json/v1/1/");
		
		
	}

}
