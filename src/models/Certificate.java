package models;

import java.io.Serializable;

/**
 * Certificate class representing a course completion certificate
 */
public class Certificate implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String certificateId;
    private String studentId;
    private String courseId;
    private String certificateNumber;
    private double finalScore;
    private String grade;
    private String issueDate;
    private String expiryDate;
    private boolean isValid;
    
    public Certificate(String certificateId, String studentId, String courseId, 
                      double finalScore, String grade) {
        this.certificateId = certificateId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.finalScore = finalScore;
        this.grade = grade;
        this.certificateNumber = generateCertificateNumber();
        this.issueDate = java.time.LocalDate.now().toString();
        this.isValid = true;
        // Expiry date after 3 years
        this.expiryDate = java.time.LocalDate.now().plusYears(3).toString();
    }
    
    private String generateCertificateNumber() {
        return "CERT-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 10000);
    }
    
    // Getters and Setters
    public String getCertificateId() {
        return certificateId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public String getCertificateNumber() {
        return certificateNumber;
    }
    
    public double getFinalScore() {
        return finalScore;
    }
    
    public void setFinalScore(double score) {
        this.finalScore = Math.min(Math.max(score, 0), 100);
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        if (grade.equals("A") || grade.equals("B") || grade.equals("C") || grade.equals("D") || grade.equals("PASS")) {
            this.grade = grade;
        }
    }
    
    public String getIssueDate() {
        return issueDate;
    }
    
    public String getExpiryDate() {
        return expiryDate;
    }
    
    public boolean isValid() {
        return isValid;
    }
    
    public void setValid(boolean valid) {
        this.isValid = valid;
    }
    
    public boolean isExpired() {
        String today = java.time.LocalDate.now().toString();
        return today.compareTo(expiryDate) > 0;
    }
    
    @Override
    public String toString() {
        return "Certificate{" +
                "certificateId='" + certificateId + '\'' +
                ", certificateNumber='" + certificateNumber + '\'' +
                ", studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", finalScore=" + String.format("%.2f", finalScore) + "%" +
                ", grade='" + grade + '\'' +
                ", issueDate='" + issueDate + '\'' +
                ", expiryDate='" + expiryDate + '\'' +
                ", isValid=" + isValid +
                ", isExpired=" + isExpired() +
                '}';
    }
}
