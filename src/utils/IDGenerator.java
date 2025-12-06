package utils;

import java.util.*;

/**
 * Utility class for ID generation
 */
public class IDGenerator {
    
    private static long userCounter = 1000;
    private static long courseCounter = 2000;
    private static long lectureCounter = 3000;
    private static long quizCounter = 4000;
    private static long questionCounter = 5000;
    private static long progressCounter = 6000;
    private static long certificateCounter = 7000;
    
    public static synchronized String generateUserId() {
        return "USER" + (++userCounter);
    }
    
    public static synchronized String generateCourseId() {
        return "COURSE" + (++courseCounter);
    }
    
    public static synchronized String generateLectureId() {
        return "LECTURE" + (++lectureCounter);
    }
    
    public static synchronized String generateQuizId() {
        return "QUIZ" + (++quizCounter);
    }
    
    public static synchronized String generateQuestionId() {
        return "QUESTION" + (++questionCounter);
    }
    
    public static synchronized String generateProgressId() {
        return "PROGRESS" + (++progressCounter);
    }
    
    public static synchronized String generateCertificateId() {
        return "CERT" + (++certificateCounter);
    }
    
    public static String generateUniqueCode() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
