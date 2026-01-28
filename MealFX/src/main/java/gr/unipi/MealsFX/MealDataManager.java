package gr.unipi.MealsFX;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import gr.unipi.meallab.model1.MealDetails;

public class MealDataManager {
    
    private static List<MealDetails> favoriteList = new ArrayList<>();
    private static List<MealDetails> cookedList = new ArrayList<>();
    
    private static String favFile = "favorites.json";
    private static String cookedFile = "cooked.json";
    private static final ObjectMapper mapper = new ObjectMapper(); // Ο "μεταφραστής" JSON

    // --- ΦΟΡΤΩΣΗ (LOAD) ---
    public static void loadData() {
        favoriteList = loadList(favFile);
        cookedList = loadList(cookedFile);
        System.out.println("Loaded: Favs=" + favoriteList.size() + ", Cooked=" + cookedList.size());
    }

    private static List<MealDetails> loadList(String filename) {
        File file = new File(filename);
        if (!file.exists()) return new ArrayList<>(); // Αν δεν υπάρχει αρχείο, επιστρέφουμε κενή λίστα

        try {
            // Τώρα διαβάζει κατευθείαν MealDetails επειδή έφτιαξες setters & constructor!
            return mapper.readValue(file, new TypeReference<List<MealDetails>>(){});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // --- ΑΠΟΘΗΚΕΥΣΗ (SAVE) ---
    private static void saveData() {
        try {
            // Γράφει κατευθείαν τα αντικείμενα σε JSON
            mapper.writeValue(new File(favFile), favoriteList);
            mapper.writeValue(new File(cookedFile), cookedList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --- FAVORITES ---
    public static List<MealDetails> getFavorites() { return favoriteList; }

    public static void addToFavorites(MealDetails m) {
        // Αν δεν υπάρχει ήδη το ID
        if (favoriteList.stream().noneMatch(x -> x.getIdMeal().equals(m.getIdMeal()))) {
            favoriteList.add(m);
            saveData(); // Αυτόματη αποθήκευση
        }
    }
    
    public static void removeFromFavoritesById(String id) {
        if (favoriteList.removeIf(m -> m.getIdMeal().equals(id))) {
            saveData();
        }
    }

    // --- COOKED ---
    public static List<MealDetails> getCooked() { return cookedList; }

    public static void addToCooked(MealDetails m) {
        if (cookedList.stream().noneMatch(x -> x.getIdMeal().equals(m.getIdMeal()))) {
            cookedList.add(m);
            saveData();
        }
    }
    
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