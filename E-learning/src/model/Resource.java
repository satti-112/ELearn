package model;

import java.io.Serializable;

public class Resource implements Serializable {
    private String resourceId;
    private String title;
    private String fileUrl;
    private String type; // PDF, DOC, PPT, etc.

    public Resource(String resourceId, String title, String fileUrl, String type) {
        this.resourceId = resourceId;
        this.title = title;
        this.fileUrl = fileUrl;
        this.type = type;
    }

    // Getters
    public String getResourceId() { return resourceId; }
    public String getTitle() { return title; }
    public String getFileUrl() { return fileUrl; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return title + " (" + type + ")";
    }
}