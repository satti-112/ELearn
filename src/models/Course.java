package models;

import java.io.Serializable;
import java.util.*;

/**
 * Course class representing an online course in the platform
 */
public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String courseId;
    private String title;
    private String description;
    private String instructorId;
    private String category;
    private List<String> lectureIds;
    private List<String> quizIds;
    private double duration; // in hours
    private String level; // BEGINNER, INTERMEDIATE, ADVANCED
    private double price;
    private int enrollmentCount;
    private double rating;
    private String createdDate;
    private List<String> enrolledStudents;
    
    public Course(String courseId, String title, String description, String instructorId, String category) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.instructorId = instructorId;
        this.category = category;
        this.lectureIds = new ArrayList<>();
        this.quizIds = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.duration = 0;
        this.level = "BEGINNER";
        this.price = 0;
        this.rating = 0;
        this.enrollmentCount = 0;
        this.createdDate = java.time.LocalDate.now().toString();
    }
    
    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getInstructorId() {
        return instructorId;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public List<String> getLectureIds() {
        return new ArrayList<>(lectureIds);
    }
    
    public void addLecture(String lectureId) {
        if (!lectureIds.contains(lectureId)) {
            lectureIds.add(lectureId);
        }
    }
    
    public void removeLecture(String lectureId) {
        lectureIds.remove(lectureId);
    }
    
    public int getLectureCount() {
        return lectureIds.size();
    }
    
    public List<String> getQuizIds() {
        return new ArrayList<>(quizIds);
    }
    
    public void addQuiz(String quizId) {
        if (!quizIds.contains(quizId)) {
            quizIds.add(quizId);
        }
    }
    
    public void removeQuiz(String quizId) {
        quizIds.remove(quizId);
    }
    
    public int getQuizCount() {
        return quizIds.size();
    }
    
    public double getDuration() {
        return duration;
    }
    
    public void setDuration(double duration) {
        this.duration = duration;
    }
    
    public String getLevel() {
        return level;
    }
    
    public void setLevel(String level) {
        if (level.equals("BEGINNER") || level.equals("INTERMEDIATE") || level.equals("ADVANCED")) {
            this.level = level;
        }
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = Math.max(price, 0);
    }
    
    public int getEnrollmentCount() {
        return enrollmentCount;
    }
    
    public double getRating() {
        return rating;
    }
    
    public void setRating(double rating) {
        this.rating = Math.min(Math.max(rating, 0), 5);
    }
    
    public String getCreatedDate() {
        return createdDate;
    }
    
    public void enrollStudent(String studentId) {
        if (!enrolledStudents.contains(studentId)) {
            enrolledStudents.add(studentId);
            enrollmentCount++;
        }
    }
    
    public void unenrollStudent(String studentId) {
        if (enrolledStudents.remove(studentId)) {
            enrollmentCount--;
        }
    }
    
    public List<String> getEnrolledStudents() {
        return new ArrayList<>(enrolledStudents);
    }
    
    public boolean hasStudent(String studentId) {
        return enrolledStudents.contains(studentId);
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", level='" + level + '\'' +
                ", lectures=" + lectureIds.size() +
                ", quizzes=" + quizIds.size() +
                ", duration=" + duration + " hours" +
                ", enrolled=" + enrollmentCount +
                ", rating=" + String.format("%.2f", rating) + "/5" +
                ", price=$" + String.format("%.2f", price) +
                '}';
    }
}
