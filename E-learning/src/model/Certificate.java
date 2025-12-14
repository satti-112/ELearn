package model;

import java.io.Serializable;
import java.util.Date;

public class Certificate implements Serializable {
    private String certificateId;
    private Student student;
    private Course course;
    private Date issueDate;
    private double finalScore;

    public Certificate(String certificateId, Student student, Course course, double finalScore) {
        this.certificateId = certificateId;
        this.student = student;
        this.course = course;
        this.finalScore = finalScore;
        this.issueDate = new Date();
    }

    // Getters
    public String getCertificateId() { return certificateId; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Date getIssueDate() { return issueDate; }
    public double getFinalScore() { return finalScore; }

    @Override
    public String toString() {
        return "Certificate for " + course.getTitle() + " - " + student.getFirstName() + " " + student.getLastName();
    }
}