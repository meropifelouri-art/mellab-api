import java.util.List;

import org.junit.Assert;
import org.junit.Test;

import gr.unipi.meallab.exception.MealLabAPIException;
import gr.unipi.meallab.model.themealdb.Meals;
import gr.unipi.meallab.model1.MealInfo;
import gr.unipi.meallab.services.MealAPIService;

public class mealAPITest {

    @Test
    public void testSearchByIngredient() throws MealLabAPIException {
        MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");
        List<MealInfo> results = mas.searchByIngredient("Rice");

        Assert.assertNotNull(results);
        Assert.assertFalse(results.isEmpty());

        for (MealInfo m : results) {
            System.out.println("Search by Ingredient"
            		+ "\nID:" + m.getIdMeal()
                    + "\nName: " + m.getStrMeal()
                    + "\nThumb: " + m.getStrMealThumb()
                    + "\n--------------------");
        }
    }

    @Test
    public void testSearchByName() throws MealLabAPIException {
        MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");
        List<MealInfo> results = mas.searchByName("Arrabiata");

        Assert.assertNotNull(results);
        Assert.assertFalse(results.isEmpty());

        for (MealInfo m : results) {
            System.out.println("Search by Name" 
            		+ "\nID: " + m.getIdMeal()
                    + "\nName: " + m.getStrMeal()
                    + "\nThumb: " + m.getStrMealThumb()
                    + "\n--------------------");
        }
    }

    @Test
    public void testLookupById() throws MealLabAPIException {
        MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");

        //  id from TheMealDB
        Meals meal = mas.lookupMealById("52772");

        Assert.assertNotNull(meal);
        Assert.assertNotNull(meal.getIdMeal());
        Assert.assertNotNull(meal.getStrMeal());

        System.out.println("Look up Recipe By ID" 
        		+ "\nID: " + meal.getIdMeal()
                + "\nName: " + meal.getStrMeal()
                + "\nCategory: " + meal.getStrCategory()
                + "\nArea: " + meal.getStrArea()
                + "\nThumb: " + meal.getStrMealThumb()
                + "\nYoutube: " + meal.getStrYoutube()
                + "\n--------------------");
    }

    @Test
    public void testRandomMeal() throws MealLabAPIException {
        MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");
        Meals meal = mas.getRandomMeal();

        Assert.assertNotNull(meal);
        Assert.assertNotNull(meal.getIdMeal());
        Assert.assertNotNull(meal.getStrMeal());

        System.out.println("Show Random Meal"
                + "\nID: " + meal.getIdMeal()
                + "\nName: " + meal.getStrMeal()
                + "\nCategory: " + meal.getStrCategory()
                + "\nArea: " + meal.getStrArea()
                + "\n--------------------");
    }

    @Test
    public void testLookupInvalidIdThrowsException() {
        MealAPIService mas = new MealAPIService("https://www.themealdb.com/api/json/v1/1/");

        try {
            mas.lookupMealById("0000000");
            Assert.fail("Expected MealLabAPIException for invalid id");
        } catch (MealLabAPIException e) {
            //exceptiontest
            System.out.println("ErrorResponse: " + e.getMessage());
            Assert.assertTrue(true);
        }
    }
}
