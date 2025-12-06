package models;

import java.io.Serializable;
import java.util.*;

/**
 * Lecture class representing a video lecture within a course
 */
public class Lecture implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String lectureId;
    private String courseId;
    private String title;
    private String description;
    private String videoUrl;
    private double duration; // in minutes
    private int order;
    private List<String> resources;
    private String transcript;
    private String createdDate;
    
    public Lecture(String lectureId, String courseId, String title, String videoUrl, double duration, int order) {
        this.lectureId = lectureId;
        this.courseId = courseId;
        this.title = title;
        this.videoUrl = videoUrl;
        this.duration = duration;
        this.order = order;
        this.resources = new ArrayList<>();
        this.createdDate = java.time.LocalDate.now().toString();
    }
    
    // Getters and Setters
    public String getLectureId() {
        return lectureId;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getVideoUrl() {
        return videoUrl;
    }
    
    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
    
    public double getDuration() {
        return duration;
    }
    
    public void setDuration(double duration) {
        this.duration = duration;
    }
    
    public int getOrder() {
        return order;
    }
    
    public void setOrder(int order) {
        this.order = order;
    }
    
    public List<String> getResources() {
        return new ArrayList<>(resources);
    }
    
    public void addResource(String resource) {
        if (!resources.contains(resource)) {
            resources.add(resource);
        }
    }
    
    public void removeResource(String resource) {
        resources.remove(resource);
    }
    
    public String getTranscript() {
        return transcript;
    }
    
    public void setTranscript(String transcript) {
        this.transcript = transcript;
    }
    
    public String getCreatedDate() {
        return createdDate;
    }
    
    @Override
    public String toString() {
        return "Lecture{" +
                "lectureId='" + lectureId + '\'' +
                ", title='" + title + '\'' +
                ", duration=" + String.format("%.1f", duration) + " min" +
                ", order=" + order +
                ", resources=" + resources.size() +
                ", videoUrl='" + videoUrl + '\'' +
                '}';
    }
}
