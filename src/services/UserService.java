package services;

import models.*;
import utils.*;
import java.util.*;

/**
 * Service for managing user authentication and registration
 */
public class UserService {
    
    private Map<String, User> users;
    private User currentUser;
    private static final String USERS_FILE = "users.dat";
    
    public UserService() {
        loadUsers();
    }
    
    @SuppressWarnings("unchecked")
    private void loadUsers() {
        Object loaded = FileManager.loadObject(USERS_FILE);
        if (loaded instanceof Map) {
            users = (Map<String, User>) loaded;
        } else {
            users = new HashMap<>();
        }
    }
    
    public void saveUsers() {
        FileManager.saveObject(USERS_FILE, users);
    }
    
    /**
     * Register a new student
     */
    public boolean registerStudent(String firstName, String lastName, String email, String password) {
        if (users.values().stream().anyMatch(u -> u.getEmail().equals(email))) {
            System.out.println("✗ Email already registered!");
            return false;
        }
        
        if (!ValidationUtil.isValidEmail(email)) {
            System.out.println("✗ Invalid email format!");
            return false;
        }
        
        if (!ValidationUtil.isValidPassword(password)) {
            System.out.println("✗ Password must be at least 6 characters!");
            return false;
        }
        
        String userId = IDGenerator.generateUserId();
        Student student = new Student(userId, firstName, lastName, email, password);
        users.put(userId, student);
        saveUsers();
        System.out.println("✓ Registration successful! User ID: " + userId);
        return true;
    }
    
    /**
     * Register a new instructor
     */
    public boolean registerInstructor(String firstName, String lastName, String email, String password, String expertise) {
        if (users.values().stream().anyMatch(u -> u.getEmail().equals(email))) {
            System.out.println("✗ Email already registered!");
            return false;
        }
        
        if (!ValidationUtil.isValidEmail(email)) {
            System.out.println("✗ Invalid email format!");
            return false;
        }
        
        if (!ValidationUtil.isValidPassword(password)) {
            System.out.println("✗ Password must be at least 6 characters!");
            return false;
        }
        
        String userId = IDGenerator.generateUserId();
        Instructor instructor = new Instructor(userId, firstName, lastName, email, password);
        instructor.setExpertise(expertise);
        users.put(userId, instructor);
        saveUsers();
        System.out.println("✓ Instructor registration successful! User ID: " + userId);
        return true;
    }
    
    /**
     * Login a user
     */
    public boolean login(String email, String password) {
        User user = users.values().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElse(null);
        
        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }
        
        if (!user.validatePassword(password)) {
            System.out.println("✗ Incorrect password!");
            return false;
        }
        
        currentUser = user;
        System.out.println("✓ Login successful! Welcome, " + user.getFullName());
        return true;
    }
    
    /**
     * Logout current user
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("✓ Logged out successfully!");
            currentUser = null;
        }
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public User getUserById(String userId) {
        return users.get(userId);
    }
    
    public User getUserByEmail(String email) {
        return users.values().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        users.values().forEach(u -> {
            if (u instanceof Student) {
                students.add((Student) u);
            }
        });
        return students;
    }
    
    public List<Instructor> getAllInstructors() {
        List<Instructor> instructors = new ArrayList<>();
        users.values().forEach(u -> {
            if (u instanceof Instructor) {
                instructors.add((Instructor) u);
            }
        });
        return instructors;
    }
    
    public boolean updateUserProfile(String userId, String firstName, String lastName, String bio) {
        User user = users.get(userId);
        if (user != null) {
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setBio(bio);
            saveUsers();
            return true;
        }
        return false;
    }
    
    public boolean changePassword(String userId, String oldPassword, String newPassword) {
        User user = users.get(userId);
        if (user != null && user.validatePassword(oldPassword)) {
            if (!ValidationUtil.isValidPassword(newPassword)) {
                System.out.println("✗ New password must be at least 6 characters!");
                return false;
            }
            user.setPassword(newPassword);
            saveUsers();
            System.out.println("✓ Password changed successfully!");
            return true;
        }
        System.out.println("✗ Invalid old password!");
        return false;
    }
}
