package model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Assignment implements Serializable {
    private String assignmentId;
    private String title;
    private String description;
    private String dueDate; // simple string for demo
    private Map<String, String> submissions; // studentId -> submission text

    public Assignment(String assignmentId, String title, String description, String dueDate) {
        this.assignmentId = assignmentId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.submissions = new HashMap<>();
    }

    public String getAssignmentId() { return assignmentId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDueDate() { return dueDate; }

    public void submit(String studentId, String submissionText) {
        submissions.put(studentId, submissionText);
    }

    public String getSubmission(String studentId) {
        return submissions.get(studentId);
    }
}
