package service;

import model.*;
import model.Module;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class DataService {

    private static final String USERS_FILE = "data/users.dat";
    private static final String COURSES_FILE = "data/courses.dat";
    private static final String CERTIFICATES_FILE = "data/certificates.dat";
    private static final String ASSIGNMENTS_FILE = "data/assignments.dat";

    private List<User> users;
    private List<Course> courses;
    private List<Certificate> certificates;
    private Map<String, java.util.List<model.Assignment>> assignmentsByCourse;

    public DataService() {
        users = new ArrayList<>();
        courses = new ArrayList<>();
        certificates = new ArrayList<>();
        assignmentsByCourse = new HashMap<>();
        loadData();
        initializeSampleData();
    }

    // ---------------- SAMPLE DATA ----------------

    private void initializeSampleData() {
        // Only generate sample data if no users exist (first run)
        if (users.isEmpty()) {

            // 1️⃣ Sample Student


                // 1️⃣ Sample Students
                // Create Ahmed
                Student student2 = new Student("stu2", "Ahmed", "ahemd@gmail.com", "123456789", "Ahmed", "Ali");
                // Create Kid
                Student student1 = new Student("stu1", "kid", "kid@school.edu", "password", "Alex", "Jordan");

                // --- FIX: Add BOTH users to the list ---
                users.add(student1);
                users.add(student2);

            // ==============================
            // 2️⃣ Grade 6 Math Course
            // ==============================
            Course math6 = new Course(
                    "math6",
                    "Grade 6 Mathematics",
                    "Core math concepts including Ratios, Proportions, and Fractions.",
                    "Mathematics",
                    0.0,
                    "Grade 6"
            );

            // --- Module 1: Ratios ---
            Module ratioModule = new Module("m6_mod1", "Ratios & Proportions", "Understanding how numbers compare", 45);
            ratioModule.addContent(new Content(
                    "c1",
                    "What is a Ratio?",
                    "A ratio indicates how many times one number contains another. For example, if there are 8 oranges and 6 lemons in a bowl of fruit, then the ratio of oranges to lemons is 8 to 6."
            ));
            ratioModule.addVideoLecture(new VideoLecture(
                    "v1",
                    "Ratio & Proportion Made Easy",
                    "https://www.youtube.com/watch?v=3sVi2JhHvWM",
                    10,
                    "Learn how to compare quantities and simplify ratios step-by-step."
            ));

            // --- Module 2: Fractions ---
            Module fractionModule = new Module("m6_mod2", "Fractions Review", "Adding and Subtracting Fractions", 50);
            fractionModule.addContent(new Content(
                    "c2",
                    "Simplifying Fractions",
                    "To simplify a fraction, divide the top and bottom by the highest number that can divide into both numbers exactly."
            ));

            math6.addModule(ratioModule); 
            math6.addModule(fractionModule);

            // Sample Quiz for math6
            Quiz mathQuiz = new Quiz("quiz_m6_1", "Ratios & Fractions Quiz", "Basic checks", 60.0, 15);
            Question mq1 = new Question("mq1", "What is the simplified form of 8/4?", 0, 10);
            mq1.addOption("2");
            mq1.addOption("4");
            mq1.addOption("1/2");
            mq1.addOption("8");
            mathQuiz.addQuestion(mq1);
            math6.addQuiz(mathQuiz);
            math6.addQuiz(mathQuiz);

            // Sample Assignment for math6
            model.Assignment assign1 = new model.Assignment("assign_m6_1", "Ratio Practice", "Solve the provided ratio exercises and submit your answers.", "No due date");
            addAssignment(math6.getCourseId(), assign1);

            // ==============================
            // 3️⃣ Grade 6 English Course
            // ==============================
            Course english6 = new Course(
                    "eng6",
                    "Grade 6 English",
                    "Grammar fundamentals, reading comprehension, and writing skills.",
                    "English",
                    0.0,
                    "Grade 6"
            );

            // --- Module 1: Parts of Speech ---
            Module grammarModule = new Module("e6_mod1", "Parts of Speech", "Nouns, Verbs, Adjectives, and more", 40);
            grammarModule.addContent(new Content(
                    "c3",
                    "The 8 Parts of Speech",
                    "Every word in the English language can be classified as one of 8 parts of speech: Noun, Pronoun, Verb, Adjective, Adverb, Preposition, Conjunction, and Interjection."
            ));
            grammarModule.addVideoLecture(new VideoLecture(
                    "v2",
                    "Parts of Speech Explained",
                    "https://www.youtube.com/watch?v=koHvVVZ9-Hs",
                    15,
                    "A complete lesson on the parts of speech for Grade 6 students."
            ));

            english6.addModule(grammarModule);

            // ==============================
            // Add courses to list
            // ==============================
            courses.add(math6);
            courses.add(english6);

            // Save the newly created sample data
            saveData();
        }
    }

    // ---------------- USER METHODS ----------------

    public User authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public boolean registerUser(User user) {
        if (getUserById(user.getUserId()) != null)
            return false;

        users.add(user);
        saveData();
        return true;
    }

    private User getUserById(String id) {
        for (User u : users)
            if (u.getUserId().equals(id))
                return u;
        return null;
    }

    // ---------------- COURSE METHODS ----------------

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public List<Course> getCoursesByCategory(String category) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCategory().equalsIgnoreCase(category)) {
                result.add(c);
            }
        }
        return result;
    }

    public void addCourse(Course course) {
        courses.add(course);
        saveData();
    }

    // ---------------- CERTIFICATE ----------------

    public void addCertificate(Certificate certificate) {
        certificates.add(certificate);
        saveData();
    }

    public List<Certificate> getStudentCertificates(Student student) {
        List<Certificate> result = new ArrayList<>();
        for (Certificate c : certificates) {
            if (c.getStudent().getUserId().equals(student.getUserId())) {
                result.add(c);
            }
        }
        return result;
    }

    // ---------------- FILE HANDLING ----------------

    @SuppressWarnings("unchecked")
    private void loadData() {
        try {
            if (new File(USERS_FILE).exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USERS_FILE));
                users = (List<User>) ois.readObject();
                ois.close();
            }

            if (new File(COURSES_FILE).exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(COURSES_FILE));
                courses = (List<Course>) ois.readObject();
                ois.close();
            }

            if (new File(CERTIFICATES_FILE).exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CERTIFICATES_FILE));
                certificates = (List<Certificate>) ois.readObject();
                ois.close();
            }

            if (new File(ASSIGNMENTS_FILE).exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ASSIGNMENTS_FILE));
                assignmentsByCourse = (Map<String, java.util.List<model.Assignment>>) ois.readObject();
                ois.close();
            }
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    private void saveData() {
        try {
            new File("data").mkdirs();

            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE));
            oos.writeObject(users);
            oos.close();

            oos = new ObjectOutputStream(new FileOutputStream(COURSES_FILE));
            oos.writeObject(courses);
            oos.close();

            oos = new ObjectOutputStream(new FileOutputStream(CERTIFICATES_FILE));
            oos.writeObject(certificates);
            oos.close();

            oos = new ObjectOutputStream(new FileOutputStream(ASSIGNMENTS_FILE));
            oos.writeObject(assignmentsByCourse);
            oos.close();

        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Assignment management
    public void addAssignment(String courseId, model.Assignment assignment) {
        assignmentsByCourse.putIfAbsent(courseId, new ArrayList<>());
        assignmentsByCourse.get(courseId).add(assignment);
        saveData();
    }

    // Enrollment
    public void enrollStudentInCourse(Student student, Course course) {
        student.enrollInCourse(course);
        saveData();
    }

    public java.util.List<model.Assignment> getAssignmentsForCourse(String courseId) {
        return assignmentsByCourse.getOrDefault(courseId, new ArrayList<>());
    }

    public boolean submitAssignment(Student student, String courseId, String assignmentId, String submissionText) {
        java.util.List<model.Assignment> assigns = assignmentsByCourse.get(courseId);
        if (assigns == null) return false;
        for (model.Assignment a : assigns) {
            if (a.getAssignmentId().equals(assignmentId)) {
                a.submit(student.getUserId(), submissionText);
                saveData();
                return true;
            }
        }
        return false;
    }

    // Quiz submission and simple completion/certificate logic
    public void submitQuizScore(Student student, String courseId, String quizId, double score) {
        student.addQuizScore(courseId, quizId, score);
        // Simple completion rule: if score >= passingScore then mark progress 100 and issue certificate
        Course found = null;
        for (Course c : courses) {
            if (c.getCourseId().equals(courseId)) { found = c; break; }
        }
        if (found != null) {
            for (Quiz q : found.getQuizzes()) {
                if (q.getQuizId().equals(quizId)) {
                    if (score >= q.getPassingScore()) {
                        student.updateProgress(courseId, 100.0);
                        // generate certificate
                        String certId = "cert_" + System.currentTimeMillis();
                        Certificate cert = new Certificate(certId, student, found, score);
                        certificates.add(cert);
                    }
                    break;
                }
            }
        }
        saveData();
    }

    // Add a question to a quiz within a course
    public boolean addQuestionToQuiz(String courseId, String quizId, Question question) {
        for (Course c : courses) {
            if (c.getCourseId().equals(courseId)) {
                for (Quiz q : c.getQuizzes()) {
                    if (q.getQuizId().equals(quizId)) {
                        q.addQuestion(question);
                        saveData();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Add a quiz to a course
    public boolean addQuizToCourse(String courseId, Quiz quiz) {
        for (Course c : courses) {
            if (c.getCourseId().equals(courseId)) {
                c.addQuiz(quiz);
                saveData();
                return true;
            }
        }
        return false;
    }
}