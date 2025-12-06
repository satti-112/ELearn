/**
 * Sample Data Generator for E-Learning Platform
 * This class can be used to populate the system with sample data for testing
 */

import models.*;
import services.*;
import utils.*;

public class SampleDataGenerator {
    
    private static UserService userService;
    private static CourseService courseService;
    private static LectureService lectureService;
    private static QuizService quizService;
    private static ProgressService progressService;
    private static CertificateService certificateService;
    
    public static void main(String[] args) {
        initializeServices();
        generateSampleData();
        System.out.println("✓ Sample data generated successfully!");
    }
    
    private static void initializeServices() {
        userService = new UserService();
        courseService = new CourseService();
        lectureService = new LectureService();
        quizService = new QuizService();
        progressService = new ProgressService();
        certificateService = new CertificateService();
    }
    
    private static void generateSampleData() {
        generateSampleUsers();
        generateSampleCourses();
        generateSampleLectures();
        generateSampleQuizzes();
        generateSampleProgress();
    }
    
    private static void generateSampleUsers() {
        System.out.println("\n--- Generating Sample Users ---");
        
        // Sample Students
        userService.registerStudent("John", "Doe", "john@example.com", "password123");
        userService.registerStudent("Jane", "Smith", "jane@example.com", "password123");
        userService.registerStudent("Mike", "Johnson", "mike@example.com", "password123");
        
        // Sample Instructors
        userService.registerInstructor("Dr.", "Chen", "dr.chen@example.com", "password123", "Java Programming");
        userService.registerInstructor("Prof.", "Williams", "prof.williams@example.com", "password123", "Web Development");
        
        System.out.println("✓ Generated 3 students and 2 instructors");
    }
    
    private static void generateSampleCourses() {
        System.out.println("\n--- Generating Sample Courses ---");
        
        // Course 1: Java Programming
        Course javaCourse = courseService.createCourse(
            "Java Programming Fundamentals",
            "Learn Java from scratch. This comprehensive course covers all fundamental concepts of Java programming including OOP, collections, and exception handling.",
            "USER1001", // Instructor ID
            "Programming"
        );
        javaCourse.setPrice(49.99);
        javaCourse.setDuration(40);
        javaCourse.setLevel("BEGINNER");
        javaCourse.setRating(4.8);
        
        // Course 2: Web Development
        Course webCourse = courseService.createCourse(
            "Full Stack Web Development",
            "Master web development with HTML, CSS, JavaScript, and backend frameworks. Build production-ready web applications.",
            "USER1002",
            "Web Development"
        );
        webCourse.setPrice(59.99);
        webCourse.setDuration(60);
        webCourse.setLevel("INTERMEDIATE");
        webCourse.setRating(4.7);
        
        // Course 3: Data Science
        Course dataCourse = courseService.createCourse(
            "Introduction to Data Science",
            "Explore data science concepts, machine learning basics, and real-world applications using Python and popular libraries.",
            "USER1001",
            "Data Science"
        );
        dataCourse.setPrice(69.99);
        dataCourse.setDuration(50);
        dataCourse.setLevel("INTERMEDIATE");
        dataCourse.setRating(4.9);
        
        courseService.saveCourses();
        System.out.println("✓ Generated 3 sample courses");
    }
    
    private static void generateSampleLectures() {
        System.out.println("\n--- Generating Sample Lectures ---");
        
        // Java course lectures
        String javaCourseId = "COURSE2001";
        lectureService.createLecture(javaCourseId, "Introduction to Java", "https://example.com/java_intro.mp4", 45, 1);
        lectureService.createLecture(javaCourseId, "Variables and Data Types", "https://example.com/java_vars.mp4", 50, 2);
        lectureService.createLecture(javaCourseId, "Object-Oriented Programming", "https://example.com/java_oop.mp4", 60, 3);
        lectureService.createLecture(javaCourseId, "Collections and Generics", "https://example.com/java_collections.mp4", 55, 4);
        lectureService.createLecture(javaCourseId, "Exception Handling", "https://example.com/java_exceptions.mp4", 40, 5);
        
        // Web course lectures
        String webCourseId = "COURSE2002";
        lectureService.createLecture(webCourseId, "HTML Basics", "https://example.com/web_html.mp4", 45, 1);
        lectureService.createLecture(webCourseId, "CSS Styling and Layouts", "https://example.com/web_css.mp4", 55, 2);
        lectureService.createLecture(webCourseId, "JavaScript Fundamentals", "https://example.com/web_js.mp4", 60, 3);
        lectureService.createLecture(webCourseId, "Backend Development", "https://example.com/web_backend.mp4", 70, 4);
        lectureService.createLecture(webCourseId, "Deployment and Best Practices", "https://example.com/web_deploy.mp4", 50, 5);
        
        // Add lectures to courses
        for (Lecture lec : lectureService.getLecturesByCourse(javaCourseId)) {
            courseService.addLectureToCourse(javaCourseId, lec.getLectureId());
        }
        
        for (Lecture lec : lectureService.getLecturesByCourse(webCourseId)) {
            courseService.addLectureToCourse(webCourseId, lec.getLectureId());
        }
        
        System.out.println("✓ Generated sample lectures for courses");
    }
    
    private static void generateSampleQuizzes() {
        System.out.println("\n--- Generating Sample Quizzes ---");
        
        // Java course quiz
        String javaCourseId = "COURSE2001";
        Quiz javaQuiz = quizService.createQuiz(javaCourseId, "Java Basics Quiz", "Test your knowledge of Java fundamentals");
        javaQuiz.setPassingScore(70);
        javaQuiz.setTimeLimit(30);
        javaQuiz.setMaxAttempts(3);
        
        // Add questions
        Question q1 = new Question(IDGenerator.generateQuestionId(), "What is the father of Java?", "MULTIPLE_CHOICE");
        q1.addOption("James Gosling");
        q1.addOption("Bjarne Stroustrup");
        q1.addOption("Guido van Rossum");
        q1.addOption("Dennis Ritchie");
        q1.setCorrectAnswer("James Gosling");
        q1.setPoints(5);
        quizService.addQuestionToQuiz(javaQuiz.getQuizId(), q1);
        
        Question q2 = new Question(IDGenerator.generateQuestionId(), "Java is platform independent", "TRUE_FALSE");
        q2.addOption("True");
        q2.addOption("False");
        q2.setCorrectAnswer("True");
        q2.setPoints(5);
        quizService.addQuestionToQuiz(javaQuiz.getQuizId(), q2);
        
        courseService.addQuizToCourse(javaCourseId, javaQuiz.getQuizId());
        
        System.out.println("✓ Generated sample quizzes with questions");
    }
    
    private static void generateSampleProgress() {
        System.out.println("\n--- Generating Sample Progress Records ---");
        
        // Enroll students in courses
        courseService.enrollStudent("COURSE2001", "USER1000");
        courseService.enrollStudent("COURSE2002", "USER1000");
        courseService.enrollStudent("COURSE2001", "USER1001");
        
        // Mark lectures as completed for student USER1000 in COURSE2001
        String studentId = "USER1000";
        String courseId = "COURSE2001";
        
        for (Lecture lec : lectureService.getLecturesByCourse(courseId)) {
            if (lec.getOrder() <= 3) { // First 3 lectures completed
                progressService.markLectureCompleted(studentId, courseId, lec.getLectureId());
            }
        }
        
        // Submit quiz score
        progressService.submitQuizScore(studentId, courseId, "QUIZ4001", 85);
        
        // Calculate overall progress
        int totalLectures = lectureService.getLecturesByCourse(courseId).size();
        int totalQuizzes = quizService.getQuizzesByCourse(courseId).size();
        progressService.calculateOverallProgress(studentId, courseId, totalLectures, totalQuizzes);
        
        // Update student progress
        Student student = (Student) userService.getUserById(studentId);
        if (student != null) {
            student.enrollCourse(courseId);
            Progress progress = progressService.getOrCreateProgress(studentId, courseId);
            student.setTotalCompletionPercentage(progress.getOverallProgress());
            userService.saveUsers();
            
            // Generate sample certificate
            certificateService.generateCertificate(studentId, courseId, 85, "B");
        }
        
        System.out.println("✓ Generated sample progress records");
    }
}
