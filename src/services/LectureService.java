package services;

import models.*;
import utils.*;
import java.util.*;

/**
 * Service for managing lectures
 */
public class LectureService {
    
    private Map<String, Lecture> lectures;
    private static final String LECTURES_FILE = "lectures.dat";
    
    public LectureService() {
        loadLectures();
    }
    
    @SuppressWarnings("unchecked")
    private void loadLectures() {
        Object loaded = FileManager.loadObject(LECTURES_FILE);
        if (loaded instanceof Map) {
            lectures = (Map<String, Lecture>) loaded;
        } else {
            lectures = new HashMap<>();
        }
    }
    
    public void saveLectures() {
        FileManager.saveObject(LECTURES_FILE, lectures);
    }
    
    /**
     * Create a new lecture
     */
    public Lecture createLecture(String courseId, String title, String videoUrl, double duration, int order) {
        String lectureId = IDGenerator.generateLectureId();
        Lecture lecture = new Lecture(lectureId, courseId, title, videoUrl, duration, order);
        lectures.put(lectureId, lecture);
        saveLectures();
        System.out.println("✓ Lecture created successfully! Lecture ID: " + lectureId);
        return lecture;
    }
    
    /**
     * Get lecture by ID
     */
    public Lecture getLectureById(String lectureId) {
        return lectures.get(lectureId);
    }
    
    /**
     * Get all lectures in a course
     */
    public List<Lecture> getLecturesByCourse(String courseId) {
        List<Lecture> courseLectures = new ArrayList<>();
        lectures.values().forEach(l -> {
            if (l.getCourseId().equals(courseId)) {
                courseLectures.add(l);
            }
        });
        // Sort by order
        courseLectures.sort(Comparator.comparingInt(Lecture::getOrder));
        return courseLectures;
    }
    
    /**
     * Get all lectures
     */
    public List<Lecture> getAllLectures() {
        return new ArrayList<>(lectures.values());
    }
    
    /**
     * Update lecture
     */
    public boolean updateLecture(String lectureId, String title, String description, double duration) {
        Lecture lecture = lectures.get(lectureId);
        if (lecture != null) {
            lecture.setTitle(title);
            lecture.setDescription(description);
            lecture.setDuration(duration);
            saveLectures();
            return true;
        }
        return false;
    }
    
    /**
     * Delete lecture
     */
    public boolean deleteLecture(String lectureId) {
        if (lectures.remove(lectureId) != null) {
            saveLectures();
            return true;
        }
        return false;
    }
    
    /**
     * Add resource to lecture
     */
    public void addResourceToLecture(String lectureId, String resource) {
        Lecture lecture = lectures.get(lectureId);
        if (lecture != null) {
            lecture.addResource(resource);
            saveLectures();
        }
    }
    
    /**
     * Set transcript for lecture
     */
    public void setTranscript(String lectureId, String transcript) {
        Lecture lecture = lectures.get(lectureId);
        if (lecture != null) {
            lecture.setTranscript(transcript);
            saveLectures();
        }
    }
    
    /**
     * Get total duration of lectures in a course (in hours)
     */
    public double getTotalCourseDuration(String courseId) {
        return getLecturesByCourse(courseId).stream()
                .mapToDouble(l -> l.getDuration() / 60.0)
                .sum();
    }
}
