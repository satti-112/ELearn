package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class User implements Serializable {
    protected String userId;
    protected String username;
    protected String email;
    protected String password;
    protected String firstName;
    protected String lastName;
    protected List<Course> enrolledCourses;

    public User(String userId, String username, String email, String password,
                String firstName, String lastName) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and setters (Encapsulation)
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPassword(){return password;
    }

    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    public List<Course> getEnrolledCourses() { return enrolledCourses; }

    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public abstract String getUserType();

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + email + ")";
    }
}