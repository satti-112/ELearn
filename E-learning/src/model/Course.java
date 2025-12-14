package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {
    private String courseId;
    private String title;
    private String description;
    private String category;
    private double price;

    private List<Module> modules;
    private List<Quiz> quizzes;


    public Course(String courseId, String title, String description, String category,
                  double price, String difficultyLevel) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;

        this.modules = new ArrayList<>();
        this.quizzes = new ArrayList<>();
    }

    // Getters and setters
    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    public List<Module> getModules() { return new ArrayList<>(modules); }
    public List<Quiz> getQuizzes() { return new ArrayList<>(quizzes); }


    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }

    public void addModule(Module module) {
        modules.add(module);
    }

    public void addQuiz(Quiz quiz) {
        quizzes.add(quiz);
    }

    public int getTotalDuration() {
        return modules.stream().mapToInt(Module::getDuration).sum();
    }

    @Override
    public String toString() {
        return title ;
    }
}