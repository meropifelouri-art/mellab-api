package gr.unipi.meallab.exception;

public class MealLabAPIException extends Exception {
    private static final long serialVersionUID = 1L;

    public MealLabAPIException(String message) {
        super(message);
    }

    public MealLabAPIException(String message, Throwable cause) {
        super(message, cause);
    }
}
