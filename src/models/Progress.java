package models;

import java.io.Serializable;
import java.util.*;

/**
 * Progress class tracking student progress in a course
 */
public class Progress implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String progressId;
    private String studentId;
    private String courseId;
    private Set<String> completedLectureIds;
    private Map<String, Integer> quizScores; // quizId -> score
    private Map<String, Integer> quizAttempts; // quizId -> attempt count
    private double overallProgress; // percentage
    private boolean isCompleted;
    private String startDate;
    private String completionDate;
    
    public Progress(String progressId, String studentId, String courseId) {
        this.progressId = progressId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.completedLectureIds = new HashSet<>();
        this.quizScores = new HashMap<>();
        this.quizAttempts = new HashMap<>();
        this.overallProgress = 0;
        this.isCompleted = false;
        this.startDate = java.time.LocalDate.now().toString();
    }
    
    // Getters and Setters
    public String getProgressId() {
        return progressId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public void markLectureCompleted(String lectureId) {
        completedLectureIds.add(lectureId);
    }
    
    public void markLectureIncomplete(String lectureId) {
        completedLectureIds.remove(lectureId);
    }
    
    public Set<String> getCompletedLectureIds() {
        return new HashSet<>(completedLectureIds);
    }
    
    public int getCompletedLecturesCount() {
        return completedLectureIds.size();
    }
    
    public boolean isLectureCompleted(String lectureId) {
        return completedLectureIds.contains(lectureId);
    }
    
    public void submitQuizScore(String quizId, int score) {
        quizScores.put(quizId, score);
        quizAttempts.put(quizId, quizAttempts.getOrDefault(quizId, 0) + 1);
    }
    
    public Integer getQuizScore(String quizId) {
        return quizScores.get(quizId);
    }
    
    public int getQuizAttempts(String quizId) {
        return quizAttempts.getOrDefault(quizId, 0);
    }
    
    public void setOverallProgress(double progress) {
        this.overallProgress = Math.min(Math.max(progress, 0), 100);
    }
    
    public double getOverallProgress() {
        return overallProgress;
    }
    
    public void markCompleted() {
        this.isCompleted = true;
        this.completionDate = java.time.LocalDate.now().toString();
    }
    
    public boolean isCompleted() {
        return isCompleted;
    }
    
    public String getStartDate() {
        return startDate;
    }
    
    public String getCompletionDate() {
        return completionDate;
    }
    
    public int getPassedQuizzesCount() {
        int count = 0;
        for (int score : quizScores.values()) {
            if (score >= 70) {
                count++;
            }
        }
        return count;
    }
    
    @Override
    public String toString() {
        return "Progress{" +
                "progressId='" + progressId + '\'' +
                ", studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", lecturesCompleted=" + completedLectureIds.size() +
                ", quizzesAttempted=" + quizScores.size() +
                ", overallProgress=" + String.format("%.2f", overallProgress) + "%" +
                ", isCompleted=" + isCompleted +
                ", startDate='" + startDate + '\'' +
                '}';
    }
}
