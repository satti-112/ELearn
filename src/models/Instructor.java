package models;

import java.util.*;

/**
 * Instructor class representing a course creator/educator in the platform
 */
public class Instructor extends User {
    private static final long serialVersionUID = 1L;
    
    private List<String> courseIds;
    private double averageRating;
    private int totalStudents;
    private String expertise;
    
    public Instructor(String userId, String firstName, String lastName, String email, String password) {
        super(userId, firstName, lastName, email, password, "INSTRUCTOR");
        this.courseIds = new ArrayList<>();
        this.averageRating = 0;
        this.totalStudents = 0;
    }
    
    public void createCourse(String courseId) {
        if (!courseIds.contains(courseId)) {
            courseIds.add(courseId);
        }
    }
    
    public void deleteCourse(String courseId) {
        courseIds.remove(courseId);
    }
    
    public List<String> getCourseIds() {
        return new ArrayList<>(courseIds);
    }
    
    public int getCoursesCount() {
        return courseIds.size();
    }
    
    public boolean ownsCourseLecture(String courseId) {
        return courseIds.contains(courseId);
    }
    
    public void setAverageRating(double rating) {
        this.averageRating = Math.min(Math.max(rating, 0), 5);
    }
    
    public double getAverageRating() {
        return averageRating;
    }
    
    public void setTotalStudents(int count) {
        this.totalStudents = count;
    }
    
    public int getTotalStudents() {
        return totalStudents;
    }
    
    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }
    
    public String getExpertise() {
        return expertise;
    }
    
    @Override
    public String toString() {
        return "Instructor{" +
                "userId='" + userId + '\'' +
                ", name='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", courses=" + courseIds.size() +
                ", totalStudents=" + totalStudents +
                ", averageRating=" + String.format("%.2f", averageRating) + "/5" +
                '}';
    }
}
