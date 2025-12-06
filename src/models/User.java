package models;

import java.io.Serializable;

/**
 * Abstract base class representing a user in the e-learning platform
 */
public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected String userId;
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String password;
    protected String role;
    protected String bio;
    protected String joinDate;
    
    public User(String userId, String firstName, String lastName, String email, 
                String password, String role) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.joinDate = java.time.LocalDate.now().toString();
    }
    
    // Getters
    public String getUserId() {
        return userId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public String getRole() {
        return role;
    }
    
    public String getBio() {
        return bio;
    }
    
    public String getJoinDate() {
        return joinDate;
    }
    
    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public boolean validatePassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", joinDate='" + joinDate + '\'' +
                '}';
    }
}
