package model;

import java.util.HashMap;
import java.util.Map;

public class Student extends User {
    private Map<String, Double> courseProgress; // courseId -> progress percentage
    private Map<String, Map<String, Double>> quizScores; // courseId -> (quizId -> score)

    public Student(String userId, String username, String email, String password,
                   String firstName, String lastName) {
        super(userId, username, email, password, firstName, lastName);
        this.courseProgress = new HashMap<>();
        this.quizScores = new HashMap<>();
    }

    public void updateProgress(String courseId, double progress) {
        courseProgress.put(courseId, Math.min(100.0, progress));
    }

    public double getProgress(String courseId) {
        return courseProgress.getOrDefault(courseId, 0.0);
    }

    public void addQuizScore(String courseId, String quizId, double score) {
        quizScores.putIfAbsent(courseId, new HashMap<>());
        quizScores.get(courseId).put(quizId, score);
    }

    public Double getQuizScore(String courseId, String quizId) {
        return quizScores.getOrDefault(courseId, new HashMap<>()).get(quizId);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}