package services;

import models.*;
import utils.*;
import java.util.*;

/**
 * Service for tracking student progress
 */
public class ProgressService {
    
    private Map<String, Progress> progress;
    private static final String PROGRESS_FILE = "progress.dat";
    
    public ProgressService() {
        loadProgress();
    }
    
    @SuppressWarnings("unchecked")
    private void loadProgress() {
        Object loaded = FileManager.loadObject(PROGRESS_FILE);
        if (loaded instanceof Map) {
            progress = (Map<String, Progress>) loaded;
        } else {
            progress = new HashMap<>();
        }
    }
    
    public void saveProgress() {
        FileManager.saveObject(PROGRESS_FILE, progress);
    }
    
    /**
     * Create or get progress for a student in a course
     */
    public Progress getOrCreateProgress(String studentId, String courseId) {
        String progressId = studentId + "_" + courseId;
        return progress.computeIfAbsent(progressId, k -> {
            Progress p = new Progress(k, studentId, courseId);
            saveProgress();
            return p;
        });
    }
    
    /**
     * Get progress by ID
     */
    public Progress getProgressById(String progressId) {
        return progress.get(progressId);
    }
    
    /**
     * Get all progress for a student
     */
    public List<Progress> getProgressByStudent(String studentId) {
        List<Progress> studentProgress = new ArrayList<>();
        progress.values().forEach(p -> {
            if (p.getStudentId().equals(studentId)) {
                studentProgress.add(p);
            }
        });
        return studentProgress;
    }
    
    /**
     * Get all progress for a course
     */
    public List<Progress> getProgressByCourse(String courseId) {
        List<Progress> courseProgress = new ArrayList<>();
        progress.values().forEach(p -> {
            if (p.getCourseId().equals(courseId)) {
                courseProgress.add(p);
            }
        });
        return courseProgress;
    }
    
    /**
     * Mark lecture as completed for a student
     */
    public void markLectureCompleted(String studentId, String courseId, String lectureId) {
        Progress p = getOrCreateProgress(studentId, courseId);
        p.markLectureCompleted(lectureId);
        saveProgress();
    }
    
    /**
     * Get completed lectures count for student in course
     */
    public int getCompletedLecturesCount(String studentId, String courseId) {
        Progress p = getOrCreateProgress(studentId, courseId);
        return p.getCompletedLecturesCount();
    }
    
    /**
     * Submit quiz score
     */
    public void submitQuizScore(String studentId, String courseId, String quizId, int score) {
        Progress p = getOrCreateProgress(studentId, courseId);
        p.submitQuizScore(quizId, score);
        saveProgress();
    }
    
    /**
     * Calculate overall course progress percentage
     */
    public void calculateOverallProgress(String studentId, String courseId, 
                                        int totalLectures, int totalQuizzes) {
        Progress p = getOrCreateProgress(studentId, courseId);
        
        int completedLectures = p.getCompletedLecturesCount();
        int passedQuizzes = p.getPassedQuizzesCount();
        
        double lectureProgress = totalLectures > 0 ? (completedLectures * 100.0 / totalLectures) : 0;
        double quizProgress = totalQuizzes > 0 ? (passedQuizzes * 100.0 / totalQuizzes) : 0;
        
        double overallProgress = (lectureProgress * 0.7 + quizProgress * 0.3);
        p.setOverallProgress(Math.min(overallProgress, 100));
        saveProgress();
    }
    
    /**
     * Mark course as completed
     */
    public void markCourseCompleted(String studentId, String courseId) {
        Progress p = getOrCreateProgress(studentId, courseId);
        p.markCompleted();
        saveProgress();
    }
    
    /**
     * Get average progress for a course
     */
    public double getAverageProgress(String courseId) {
        List<Progress> courseProgress = getProgressByCourse(courseId);
        if (courseProgress.isEmpty()) return 0;
        return courseProgress.stream()
                .mapToDouble(Progress::getOverallProgress)
                .average()
                .orElse(0);
    }
    
    /**
     * Get completion rate for a course
     */
    public double getCompletionRate(String courseId) {
        List<Progress> courseProgress = getProgressByCourse(courseId);
        if (courseProgress.isEmpty()) return 0;
        long completed = courseProgress.stream().filter(Progress::isCompleted).count();
        return (completed * 100.0 / courseProgress.size());
    }
}
