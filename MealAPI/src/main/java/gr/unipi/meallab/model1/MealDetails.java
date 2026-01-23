package gr.unipi.meallab.model1;

import java.util.ArrayList;

import java.util.List;

import gr.unipi.meallab.model.themealdb.Meals;

public class MealDetails {

    private final String idMeal;
    private final String strMeal;
    private final String strMealThumb;
    private final String strInstructions;
    private final String strCategory;
    private final String strArea;

    
    private final List<String> ingredientsWithMeasures;

    public MealDetails(Meals m) { // we take the values from meals and we lock them here!!!!
        this.idMeal = m.getIdMeal();
        this.strMeal = m.getStrMeal();
        this.strMealThumb = m.getStrMealThumb();
        this.strInstructions = m.getStrInstructions();
        this.strCategory = m.getStrCategory();
        this.strArea = m.getStrArea();

        this.ingredientsWithMeasures = buildIngredientsWithMeasures(m);    //den kouvalame 20fields , we make a clear list
    }

    private List<String> buildIngredientsWithMeasures(Meals m) {
        List<String> list = new ArrayList<>();   //empty list , we fulfill it

        String[] ingredients = new String[] {
            m.getStrIngredient1(), m.getStrIngredient2(), m.getStrIngredient3(), m.getStrIngredient4(), m.getStrIngredient5(),
            m.getStrIngredient6(), m.getStrIngredient7(), m.getStrIngredient8(), m.getStrIngredient9(), m.getStrIngredient10(),
            m.getStrIngredient11(), m.getStrIngredient12(), m.getStrIngredient13(), m.getStrIngredient14(), m.getStrIngredient15(),
            m.getStrIngredient16(), m.getStrIngredient17(), m.getStrIngredient18(), m.getStrIngredient19(), m.getStrIngredient20()
        };

        String[] measures = new String[] {
            m.getStrMeasure1(), m.getStrMeasure2(), m.getStrMeasure3(), m.getStrMeasure4(), m.getStrMeasure5(),
            m.getStrMeasure6(), m.getStrMeasure7(), m.getStrMeasure8(), m.getStrMeasure9(), m.getStrMeasure10(),
            m.getStrMeasure11(), m.getStrMeasure12(), m.getStrMeasure13(), m.getStrMeasure14(), m.getStrMeasure15(),
            m.getStrMeasure16(), m.getStrMeasure17(), m.getStrMeasure18(), m.getStrMeasure19(), m.getStrMeasure20()
        };

        for (int i = 0; i < ingredients.length; i++) {  //kanei loop apo 0-19 
            String ing = ingredients[i];
            if (ing == null || ing.equals("")) {  //if some ingredient doesnt exist , no ""
                continue;
            }

            String meas = measures[i];
            if (meas == null || meas.equals("")) {
                list.add(ing);      //an den yparhei meas vazo mono ingredient
            } else {
                list.add(ing + " - " + meas); //allios vazo ing-meas
            }
        }

        return list;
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

    public String getStrInstructions() {
        return strInstructions;
    }

    public String getStrCategory() {
        return strCategory;
    }

    public String getStrArea() {
        return strArea;
    }

    public List<String> getIngredientsWithMeasures() {
        return ingredientsWithMeasures;
    }
}

    
