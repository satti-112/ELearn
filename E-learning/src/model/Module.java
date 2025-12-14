package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Module implements Serializable {
    private String moduleId;
    private String title;
    private String description;
    private int duration;

    // These lists hold your data
    private List<VideoLecture> videoLectures;
    private List<Resource> resources;
    private List<Content> contents; // <--- This was null!

    public Module(String moduleId, String title, String description, int duration) {
        this.moduleId = moduleId;
        this.title = title;
        this.description = description;
        this.duration = duration;

        // Initialize ALL lists here
        this.videoLectures = new ArrayList<>();
        this.resources = new ArrayList<>();
        this.contents = new ArrayList<>(); // ✅ ADD THIS LINE
    }

    // ... rest of your code (getters, setters, add methods) ...

    public String getModuleId() { return moduleId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getDuration() { return duration; }
    public List<VideoLecture> getVideoLectures() { return new ArrayList<>(videoLectures); }
    public List<Resource> getResources() { return new ArrayList<>(resources); }

    public void addContent(Content content) {
        contents.add(content); // Now this will work because contents is not null
    }

    public List<Content> getContents() {
        return new ArrayList<>(contents);
    }

    public void addVideoLecture(VideoLecture video) {
        videoLectures.add(video);
    }

    public void addResource(Resource resource) {
        resources.add(resource);
    }

    @Override
    public String toString() {
        return title + " (" + duration + " min)";
    }
}