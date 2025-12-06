package utils;

/**
 * Utility class for validation
 */
public class ValidationUtil {
    
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
    
    public static boolean isValidName(String name) {
        return name != null && name.length() >= 2 && name.matches("^[a-zA-Z\\s]+$");
    }
    
    public static boolean isValidScore(int score) {
        return score >= 0 && score <= 100;
    }
    
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    public static boolean isPositive(double value) {
        return value > 0;
    }
}
