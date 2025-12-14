package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Question implements Serializable {
    private String questionId;
    private String questionText;
    private List<String> options;
    private int correctOptionIndex;
    private int points;

    public Question(String questionId, String questionText, int correctOptionIndex, int points) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.correctOptionIndex = correctOptionIndex;
        this.points = points;
        this.options = new ArrayList<>();
    }

    // Getters and setters
    public String getQuestionId() { return questionId; }
    public String getQuestionText() { return questionText; }
    public List<String> getOptions() { return new ArrayList<>(options); }
    public int getCorrectOptionIndex() { return correctOptionIndex; }
    public int getPoints() { return points; }

    public void addOption(String option) {
        options.add(option);
    }

    public boolean isCorrect(int selectedOption) {
        return selectedOption == correctOptionIndex;
    }

    @Override
    public String toString() {
        return questionText;
    }
}