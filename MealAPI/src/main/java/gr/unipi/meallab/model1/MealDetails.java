package gr.unipi.meallab.model1;

import java.util.ArrayList;
import java.util.List;
import gr.unipi.meallab.model.themealdb.Meals;

/**
 * MealDetails class keeps only the useful details of a meal to use them in the application.
 * 
 * (Used to show the details in the right pane.
 * Used to save the meal in the favorites and cooked.)
 */
public class MealDetails {

    // Αφαιρέσαμε το 'final' για να μπορούμε να τα αλλάξουμε (απαραίτητο για το JSON/CSV)
    private String idMeal;
    private String strMeal;
    private String strMealThumb;
    private String strInstructions;
    private String strCategory;
    private String strArea;

    /**
     * Keeps the ingredients with their measures as one of the meal details.
     */
    private List<String> ingredientsWithMeasures;

    // --- 1. Ο ΚΕΝΟΣ CONSTRUCTOR (ΑΠΑΡΑΙΤΗΤΟΣ ΓΙΑ ΤΟ JSON) ---
    public MealDetails() {
        // Τον χρειάζεται η Jackson βιβλιοθήκη για να δημιουργήσει το αντικείμενο
    }

    // --- 2. Ο CONSTRUCTOR ΠΟΥ ΕΙΧΕΣ (ΓΙΑ ΤΟ API) ---
    public MealDetails(Meals m) { 
        this.idMeal = m.getIdMeal();
        this.strMeal = m.getStrMeal();
        this.strMealThumb = m.getStrMealThumb();
        this.strInstructions = m.getStrInstructions();
        this.strCategory = m.getStrCategory();
        this.strArea = m.getStrArea();

        this.ingredientsWithMeasures = buildIngredientsWithMeasures(m);   
    }

    /**
     * Creates list with ingredients with their corresponding measures.
     * 
     * Ignores empty ingredients Strings or null.
     * If measures Strings are empty or null only add the ingredient,
     * otherwise add both.
     * 
     * (Used in showMealDetailsInUI())
     * 
     * @param m the meal to show in details
     * @return the list of ingredients and their measures
     */
    private List<String> buildIngredientsWithMeasures(Meals m) {
        List<String> list = new ArrayList<>();   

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

        // Fill 'list' with ingredients and their corresponding measures
        for (int i = 0; i < ingredients.length; i++) { 
            String ing = ingredients[i];
            if (ing == null || ing.trim().equals("")) { 
                continue;
            }

            String meas = measures[i];
            if (meas == null || meas.trim().equals("")) {
                list.add(ing);      
            } else {
                list.add(ing + " - " + meas); 
            }
        }

        return list;
    }

    // --- GETTERS ---
    public String getIdMeal() { return idMeal; }
    public String getStrMeal() { return strMeal; }
    public String getStrMealThumb() { return strMealThumb; }
    public String getStrInstructions() { return strInstructions; }
    public String getStrCategory() { return strCategory; }
    public String getStrArea() { return strArea; }
    public List<String> getIngredientsWithMeasures() { return ingredientsWithMeasures; }

    // --- 3. SETTERS (ΑΠΑΡΑΙΤΗΤΟΙ ΓΙΑ ΤΟ JSON) ---
    public void setIdMeal(String idMeal) { this.idMeal = idMeal; }
    public void setStrMeal(String strMeal) { this.strMeal = strMeal; }
    public void setStrMealThumb(String strMealThumb) { this.strMealThumb = strMealThumb; }
    public void setStrInstructions(String strInstructions) { this.strInstructions = strInstructions; }
    public void setStrCategory(String strCategory) { this.strCategory = strCategory; }
    public void setStrArea(String strArea) { this.strArea = strArea; }
    public void setIngredientsWithMeasures(List<String> ingredientsWithMeasures) { this.ingredientsWithMeasures = ingredientsWithMeasures; }
}