package models;

import java.io.Serializable;
import java.util.*;

/**
 * Quiz class representing a course assessment
 */
public class Quiz implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String quizId;
    private String courseId;
    private String title;
    private String description;
    private List<Question> questions;
    private int passingScore; // percentage
    private int timeLimit; // in minutes
    private int maxAttempts;
    private int totalPoints;
    private String createdDate;
    
    public Quiz(String quizId, String courseId, String title) {
        this.quizId = quizId;
        this.courseId = courseId;
        this.title = title;
        this.questions = new ArrayList<>();
        this.passingScore = 70;
        this.timeLimit = 60;
        this.maxAttempts = 3;
        this.totalPoints = 0;
        this.createdDate = java.time.LocalDate.now().toString();
    }
    
    // Getters and Setters
    public String getQuizId() {
        return quizId;
    }
    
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
    
    public List<Question> getQuestions() {
        return new ArrayList<>(questions);
    }
    
    public void addQuestion(Question question) {
        questions.add(question);
        calculateTotalPoints();
    }
    
    public void removeQuestion(String questionId) {
        questions.removeIf(q -> q.getQuestionId().equals(questionId));
        calculateTotalPoints();
    }
    
    public int getQuestionCount() {
        return questions.size();
    }
    
    public int getPassingScore() {
        return passingScore;
    }
    
    public void setPassingScore(int score) {
        this.passingScore = Math.min(Math.max(score, 0), 100);
    }
    
    public int getTimeLimit() {
        return timeLimit;
    }
    
    public void setTimeLimit(int minutes) {
        this.timeLimit = minutes;
    }
    
    public int getMaxAttempts() {
        return maxAttempts;
    }
    
    public void setMaxAttempts(int attempts) {
        this.maxAttempts = attempts;
    }
    
    public int getTotalPoints() {
        return totalPoints;
    }
    
    private void calculateTotalPoints() {
        totalPoints = 0;
        for (Question q : questions) {
            totalPoints += q.getPoints();
        }
    }
    
    public String getCreatedDate() {
        return createdDate;
    }
    
    @Override
    public String toString() {
        return "Quiz{" +
                "quizId='" + quizId + '\'' +
                ", title='" + title + '\'' +
                ", questions=" + questions.size() +
                ", totalPoints=" + totalPoints +
                ", passingScore=" + passingScore + "%" +
                ", timeLimit=" + timeLimit + " min" +
                ", maxAttempts=" + maxAttempts +
                '}';
    }
}
