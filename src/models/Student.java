package models;

import java.util.*;

/**
 * Student class representing a learner in the e-learning platform
 */
public class Student extends User {
    private static final long serialVersionUID = 1L;
    
    private List<String> enrolledCourseIds;
    private List<String> certificateIds;
    private double totalCompletionPercentage;
    private int coursesCompleted;
    
    public Student(String userId, String firstName, String lastName, String email, String password) {
        super(userId, firstName, lastName, email, password, "STUDENT");
        this.enrolledCourseIds = new ArrayList<>();
        this.certificateIds = new ArrayList<>();
        this.totalCompletionPercentage = 0;
        this.coursesCompleted = 0;
    }
    
    public void enrollCourse(String courseId) {
        if (!enrolledCourseIds.contains(courseId)) {
            enrolledCourseIds.add(courseId);
        }
    }
    
    public void unenrollCourse(String courseId) {
        enrolledCourseIds.remove(courseId);
    }
    
    public List<String> getEnrolledCourseIds() {
        return new ArrayList<>(enrolledCourseIds);
    }
    
    public boolean isEnrolledInCourse(String courseId) {
        return enrolledCourseIds.contains(courseId);
    }
    
    public void addCertificate(String certificateId) {
        if (!certificateIds.contains(certificateId)) {
            certificateIds.add(certificateId);
        }
    }
    
    public List<String> getCertificateIds() {
        return new ArrayList<>(certificateIds);
    }
    
    public void setTotalCompletionPercentage(double percentage) {
        this.totalCompletionPercentage = Math.min(percentage, 100);
    }
    
    public double getTotalCompletionPercentage() {
        return totalCompletionPercentage;
    }
    
    public void incrementCoursesCompleted() {
        this.coursesCompleted++;
    }
    
    public int getCoursesCompleted() {
        return coursesCompleted;
    }
    
    public int getEnrolledCoursesCount() {
        return enrolledCourseIds.size();
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "userId='" + userId + '\'' +
                ", name='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", enrolledCourses=" + enrolledCourseIds.size() +
                ", certificatesEarned=" + certificateIds.size() +
                ", completionPercentage=" + String.format("%.2f", totalCompletionPercentage) + "%" +
                '}';
    }
}
