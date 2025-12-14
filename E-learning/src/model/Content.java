package model;

import java.io.Serializable;

public class Content implements Serializable {

    private String contentId;
    private String heading;
    private String text;   // explanation

    public Content(String contentId, String heading, String text) {
        this.contentId = contentId;
        this.heading = heading;
        this.text = text;
    }

    public String getContentId() {
        return contentId;
    }

    // ---------------------------------------------
    // Methods used by StudentDashboard / GUI
    // ---------------------------------------------

    // Returns the heading (Title of the page)
    public String getTitle() {
        return heading;
    }

    // Returns the main explanation text (Body of the page)
    public String getBody() {
        return text;
    }

    // ---------------------------------------------
    // Standard Getters
    // ---------------------------------------------

    public String getHeading() {
        return heading;
    }

    public String getText() {
        return text;
    }

    // Used by JTree to display the name of the node
    @Override
    public String toString() {
        return heading;
    }
}