package models;

import java.io.Serializable;
import java.util.*;

/**
 * Question class representing a quiz question
 */
public class Question implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String questionId;
    private String questionText;
    private String type; // MULTIPLE_CHOICE, TRUE_FALSE, SHORT_ANSWER
    private List<String> options;
    private String correctAnswer;
    private String explanation;
    private int points;
    
    public Question(String questionId, String questionText, String type) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.type = type;
        this.options = new ArrayList<>();
        this.points = 1;
    }
    
    // Getters and Setters
    public String getQuestionId() {
        return questionId;
    }
    
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public List<String> getOptions() {
        return new ArrayList<>(options);
    }
    
    public void addOption(String option) {
        options.add(option);
    }
    
    public void removeOption(int index) {
        if (index >= 0 && index < options.size()) {
            options.remove(index);
        }
    }
    
    public String getCorrectAnswer() {
        return correctAnswer;
    }
    
    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
    
    public String getExplanation() {
        return explanation;
    }
    
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
    
    public int getPoints() {
        return points;
    }
    
    public void setPoints(int points) {
        this.points = Math.max(points, 1);
    }
    
    public boolean isCorrect(String answer) {
        return correctAnswer != null && correctAnswer.equalsIgnoreCase(answer);
    }
    
    @Override
    public String toString() {
        return "Question{" +
                "questionId='" + questionId + '\'' +
                ", text='" + questionText + '\'' +
                ", type='" + type + '\'' +
                ", options=" + options.size() +
                ", points=" + points +
                '}';
    }
}
