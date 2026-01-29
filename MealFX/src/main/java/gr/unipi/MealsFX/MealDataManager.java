package gr.unipi.MealsFX;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import gr.unipi.meallab.model1.MealDetails;

/**
 * The MealDataManager class manages the favorites and the cooked meals.
 * It can handle the favorites and cooked lists and save them in files or load the lists
 * from them.
 */
public class MealDataManager {
    
    private static List<MealDetails> favoriteList = new ArrayList<>();
    private static List<MealDetails> cookedList = new ArrayList<>();
    
    private static String favFile = "favorites.json";
    private static String cookedFile = "cooked.json";
    
    /**
     * The JSON "compiler"
     */
    private static final ObjectMapper mapper = new ObjectMapper();

    // --- LOAD ---
    /**
     * Loads the favorites (favoriteList) and cooked (cookedList) from their
     * corresponding files.
     */
    public static void loadData() {
        favoriteList = loadList(favFile);
        cookedList = loadList(cookedFile);
        System.out.println("Loaded: Favorites=" + favoriteList.size() + ", Cooked=" + cookedList.size());
    }

    /**
     * Helper method where the list of MealDetails gets deserialized and loaded
     * from its file.
     * 
     * @param filename the name of the file from where the list of MealDetails will be loaded
     * @return list of MealDetails
     */
    private static List<MealDetails> loadList(String filename) {
        
    	File file = new File(filename);
        
        if (!file.exists()) return new ArrayList<>();

        try {
        	// Reads the MealDetails from the file and returns them as a list
            return mapper.readValue(file, new TypeReference<List<MealDetails>>(){});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // --- SAVE ---
    /**
     * Helper method where the lists of favorites (favoriteList) and cooked (cookedList)
     * get stored in their corresponding files.
     */
    private static void saveData() {
        try {
        	// Writes the favoriteList and cookedList in the JSON file
            mapper.writeValue(new File(favFile), favoriteList);
            mapper.writeValue(new File(cookedFile), cookedList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --- FAVORITES ---
    public static List<MealDetails> getFavorites() { return favoriteList; }

    /**
     * Adds the MealDetails of a meal to the favorites list (favoriteList). It automatically
     * stores the new MealDetails lists (favoriteList, cookedList) to their files.
     * 
     * @param m current MealDetails of the meal to add
     */
    public static void addToFavorites(MealDetails m) {
        // If there is not the ID already in the favoriteList
        if (favoriteList.stream().noneMatch(x -> x.getIdMeal().equals(m.getIdMeal()))) {
            favoriteList.add(m);
            saveData();
        }
    }
    
    /**
     * Removes the MealDetails of a meal from the the favorites list (favoriteList)
     * by its id. It automatically stores the new MealDetails lists (favoriteList, cookedList)
     * to their files.
     * 
     * @param id the id of the MealDetails of the meal to get removed
     */
    public static void removeFromFavoritesById(String id) {
        if (favoriteList.removeIf(m -> m.getIdMeal().equals(id))) {
            saveData();
        }
    }

    // --- COOKED ---
    public static List<MealDetails> getCooked() { return cookedList; }

    /**
     * Adds the MealDetails of a meal to the cooked list (cookedList). It automatically
     * stores the new MealDetails lists (favoriteList, cookedList) to their files.
     * 
     * @param m current MealDetails of the meal to add
     */
    public static void addToCooked(MealDetails m) {
        if (cookedList.stream().noneMatch(x -> x.getIdMeal().equals(m.getIdMeal()))) {
            cookedList.add(m);
            saveData();
        }
    }
    
    /**
     * Removes the MealDetails of a meal from the the cooked list (cookedList) by its
     * id. It automatically stores the new MealDetails lists (favoriteList, cookedList)
     * to their files.
     * 
     * @param id the id of the MealDetails of the meal to get removed
     */
    public static void removeFromCookedById(String id) {
         if (cookedList.removeIf(m -> m.getIdMeal().equals(id))) {
            saveData();
        }
    }
    
    // Used only for testing
    // ------------------------
    public static void setFavFile(String filename) {
    	favFile = filename;
    }
    
    public static void setCookedFile(String filename) {
    	cookedFile = filename;
    }
    
    public static void resetFilesToDefault() {
    	favFile = "favorites.json";
    	cookedFile = "cooked.json";
    }
}