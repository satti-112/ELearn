package services;

import models.*;
import utils.*;
import java.util.*;

/**
 * Service for managing courses
 */
public class CourseService {
    
    private Map<String, Course> courses;
    private static final String COURSES_FILE = "courses.dat";
    
    public CourseService() {
        loadCourses();
    }
    
    @SuppressWarnings("unchecked")
    private void loadCourses() {
        Object loaded = FileManager.loadObject(COURSES_FILE);
        if (loaded instanceof Map) {
            courses = (Map<String, Course>) loaded;
        } else {
            courses = new HashMap<>();
        }
    }
    
    public void saveCourses() {
        FileManager.saveObject(COURSES_FILE, courses);
    }
    
    /**
     * Create a new course
     */
    public Course createCourse(String title, String description, String instructorId, String category) {
        String courseId = IDGenerator.generateCourseId();
        Course course = new Course(courseId, title, description, instructorId, category);
        courses.put(courseId, course);
        saveCourses();
        System.out.println("✓ Course created successfully! Course ID: " + courseId);
        return course;
    }
    
    /**
     * Get course by ID
     */
    public Course getCourseById(String courseId) {
        return courses.get(courseId);
    }
    
    /**
     * Get all courses
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }
    
    /**
     * Get courses by instructor
     */
    public List<Course> getCoursesByInstructor(String instructorId) {
        List<Course> instructorCourses = new ArrayList<>();
        courses.values().forEach(c -> {
            if (c.getInstructorId().equals(instructorId)) {
                instructorCourses.add(c);
            }
        });
        return instructorCourses;
    }
    
    /**
     * Get courses by category
     */
    public List<Course> getCoursesByCategory(String category) {
        List<Course> categoryCourses = new ArrayList<>();
        courses.values().forEach(c -> {
            if (c.getCategory().equals(category)) {
                categoryCourses.add(c);
            }
        });
        return categoryCourses;
    }
    
    /**
     * Update course details
     */
    public boolean updateCourse(String courseId, String title, String description, String category) {
        Course course = courses.get(courseId);
        if (course != null) {
            course.setTitle(title);
            course.setDescription(description);
            course.setCategory(category);
            saveCourses();
            return true;
        }
        return false;
    }
    
    /**
     * Delete course
     */
    public boolean deleteCourse(String courseId) {
        if (courses.remove(courseId) != null) {
            saveCourses();
            System.out.println("✓ Course deleted successfully!");
            return true;
        }
        return false;
    }
    
    /**
     * Enroll student in course
     */
    public boolean enrollStudent(String courseId, String studentId) {
        Course course = courses.get(courseId);
        if (course != null) {
            course.enrollStudent(studentId);
            saveCourses();
            return true;
        }
        return false;
    }
    
    /**
     * Unenroll student from course
     */
    public boolean unenrollStudent(String courseId, String studentId) {
        Course course = courses.get(courseId);
        if (course != null) {
            course.unenrollStudent(studentId);
            saveCourses();
            return true;
        }
        return false;
    }
    
    /**
     * Add lecture to course
     */
    public void addLectureToCourse(String courseId, String lectureId) {
        Course course = courses.get(courseId);
        if (course != null) {
            course.addLecture(lectureId);
            saveCourses();
        }
    }
    
    /**
     * Remove lecture from course
     */
    public void removeLectureFromCourse(String courseId, String lectureId) {
        Course course = courses.get(courseId);
        if (course != null) {
            course.removeLecture(lectureId);
            saveCourses();
        }
    }
    
    /**
     * Add quiz to course
     */
    public void addQuizToCourse(String courseId, String quizId) {
        Course course = courses.get(courseId);
        if (course != null) {
            course.addQuiz(quizId);
            saveCourses();
        }
    }
    
    /**
     * Get total enrollment count
     */
    public int getTotalEnrollments() {
        return courses.values().stream().mapToInt(Course::getEnrollmentCount).sum();
    }
    
    /**
     * Get average course rating
     */
    public double getAverageCourseRating() {
        if (courses.isEmpty()) return 0;
        return courses.values().stream()
                .mapToDouble(Course::getRating)
                .average()
                .orElse(0);
    }
}
