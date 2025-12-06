package services;

import models.*;
import utils.*;
import java.util.*;

/**
 * Service for managing quizzes and questions
 */
public class QuizService {
    
    private Map<String, Quiz> quizzes;
    private static final String QUIZZES_FILE = "quizzes.dat";
    
    public QuizService() {
        loadQuizzes();
    }
    
    @SuppressWarnings("unchecked")
    private void loadQuizzes() {
        Object loaded = FileManager.loadObject(QUIZZES_FILE);
        if (loaded instanceof Map) {
            quizzes = (Map<String, Quiz>) loaded;
        } else {
            quizzes = new HashMap<>();
        }
    }
    
    public void saveQuizzes() {
        FileManager.saveObject(QUIZZES_FILE, quizzes);
    }
    
    /**
     * Create a new quiz
     */
    public Quiz createQuiz(String courseId, String title, String description) {
        String quizId = IDGenerator.generateQuizId();
        Quiz quiz = new Quiz(quizId, courseId, title);
        quiz.setDescription(description);
        quizzes.put(quizId, quiz);
        saveQuizzes();
        System.out.println("✓ Quiz created successfully! Quiz ID: " + quizId);
        return quiz;
    }
    
    /**
     * Get quiz by ID
     */
    public Quiz getQuizById(String quizId) {
        return quizzes.get(quizId);
    }
    
    /**
     * Get all quizzes in a course
     */
    public List<Quiz> getQuizzesByCourse(String courseId) {
        List<Quiz> courseQuizzes = new ArrayList<>();
        quizzes.values().forEach(q -> {
            if (q.getCourseId().equals(courseId)) {
                courseQuizzes.add(q);
            }
        });
        return courseQuizzes;
    }
    
    /**
     * Get all quizzes
     */
    public List<Quiz> getAllQuizzes() {
        return new ArrayList<>(quizzes.values());
    }
    
    /**
     * Add question to quiz
     */
    public void addQuestionToQuiz(String quizId, Question question) {
        Quiz quiz = quizzes.get(quizId);
        if (quiz != null) {
            quiz.addQuestion(question);
            saveQuizzes();
        }
    }
    
    /**
     * Remove question from quiz
     */
    public void removeQuestionFromQuiz(String quizId, String questionId) {
        Quiz quiz = quizzes.get(quizId);
        if (quiz != null) {
            quiz.removeQuestion(questionId);
            saveQuizzes();
        }
    }
    
    /**
     * Calculate quiz score
     */
    public int calculateQuizScore(String quizId, Map<String, String> answers) {
        Quiz quiz = quizzes.get(quizId);
        if (quiz == null) return 0;
        
        int score = 0;
        for (Question q : quiz.getQuestions()) {
            String studentAnswer = answers.get(q.getQuestionId());
            if (q.isCorrect(studentAnswer)) {
                score += q.getPoints();
            }
        }
        return score;
    }
    
    /**
     * Check if quiz is passed
     */
    public boolean isQuizPassed(String quizId, int score) {
        Quiz quiz = quizzes.get(quizId);
        if (quiz == null) return false;
        
        double percentage = (double) score / quiz.getTotalPoints() * 100;
        return percentage >= quiz.getPassingScore();
    }
    
    /**
     * Update quiz settings
     */
    public void updateQuizSettings(String quizId, int passingScore, int timeLimit, int maxAttempts) {
        Quiz quiz = quizzes.get(quizId);
        if (quiz != null) {
            quiz.setPassingScore(passingScore);
            quiz.setTimeLimit(timeLimit);
            quiz.setMaxAttempts(maxAttempts);
            saveQuizzes();
        }
    }
    
    /**
     * Delete quiz
     */
    public boolean deleteQuiz(String quizId) {
        if (quizzes.remove(quizId) != null) {
            saveQuizzes();
            return true;
        }
        return false;
    }
}
