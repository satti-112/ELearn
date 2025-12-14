package model;

import java.io.Serializable;

public class VideoLecture implements Serializable {



    private String videoId;
    private String title;
    private String videoUrl;     // YouTube / Local file / Drive link
    private int duration;        // in minutes
    private String description;

    // ---------------- CONSTRUCTOR ----------------
    public VideoLecture(String videoId, String title, String videoUrl,
                        int duration, String description) {

        this.videoId = videoId;
        this.title = title;
        this.videoUrl = videoUrl;
        this.duration = duration;
        this.description = description;
    }

    // ---------------- GETTERS ----------------
    public String getVideoId() {
        return videoId;
    }

    public String getTitle() {
        return title;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public int getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }

    // ---------------- SETTERS (OPTIONAL) ----------------
    public void setTitle(String title) {
        this.title = title;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // ---------------- UTILITY ----------------
    public boolean hasVideoUrl() {
        return videoUrl != null && !videoUrl.trim().isEmpty();
    }

    // ---------------- DISPLAY ----------------
    @Override
    public String toString() {
        return title + " (" + duration + " min)";
    }

    public String getUrl() {
        return videoUrl;
    }
}
