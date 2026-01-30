package gr.unipi.meallab.exception;

/**
 * Custom Checked Exception to unify API-related errors
 */
public class MealLabAPIException extends Exception {
    private static final long serialVersionUID = 1L;
    
    /**
     * Triggered when the API call is technically successful but returns no data (e.g., 404-like null results)
     */
    public MealLabAPIException(String message) {
        super(message);
    }
    
    /**
     * Wraps technical failures (IOException, URISyntaxException) to provide context 
     */
    public MealLabAPIException(String message, Throwable cause) {
        super(message, cause);
    }
}
