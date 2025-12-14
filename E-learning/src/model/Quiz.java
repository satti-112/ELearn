package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Quiz implements Serializable {
    private String quizId;
    private String title;
    private String description;
    private List<Question> questions;
    private double passingScore; // percentage
    private int timeLimit; // in minutes

    public Quiz(String quizId, String title, String description, double passingScore, int timeLimit) {
        this.quizId = quizId;
        this.title = title;
        this.description = description;
        this.passingScore = passingScore;
        this.timeLimit = timeLimit;
        this.questions = new ArrayList<>();
    }

    // Getters and setters
    public String getQuizId() { return quizId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getPassingScore() { return passingScore; }
    public int getTimeLimit() { return timeLimit; }
    public List<Question> getQuestions() { return new ArrayList<>(questions); }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public int getTotalPoints() {
        return questions.stream().mapToInt(Question::getPoints).sum();
    }

    @Override
    public String toString() {
        return title + " (" + questions.size() + " questions)";
    }
}