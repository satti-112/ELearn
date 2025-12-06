import models.*;
import services.*;
import ui.*;
import utils.*;
import java.util.*;

/**
 * Main E-Learning Platform Application
 * A comprehensive console-based e-learning platform with OOP implementation
 */
public class ELearningApp {
    
    private UserService userService;
    private CourseService courseService;
    private LectureService lectureService;
    private QuizService quizService;
    private ProgressService progressService;
    private CertificateService certificateService;
    
    public ELearningApp() {
        this.userService = new UserService();
        this.courseService = new CourseService();
        this.lectureService = new LectureService();
        this.quizService = new QuizService();
        this.progressService = new ProgressService();
        this.certificateService = new CertificateService();
    }
    
    public void start() {
        ConsoleUI.printHeader("WELCOME TO E-LEARNING PLATFORM");
        System.out.println(ConsoleUI.BOLD + "Your Gateway to Online Learning" + ConsoleUI.RESET);
        
        while (true) {
            if (userService.getCurrentUser() == null) {
                showAuthenticationMenu();
            } else {
                User currentUser = userService.getCurrentUser();
                if (currentUser instanceof Student) {
                    showStudentMenu((Student) currentUser);
                } else if (currentUser instanceof Instructor) {
                    showInstructorMenu((Instructor) currentUser);
                }
            }
        }
    }
    
    private void showAuthenticationMenu() {
        ConsoleUI.printHeader("Authentication");
        String[] options = {"Register as Student", "Register as Instructor", "Login", "View All Courses", "Exit"};
        ConsoleUI.printMenu(options);
        
        int choice = ConsoleUI.getMenuChoice(options.length);
        
        switch (choice) {
            case 1 -> registerStudent();
            case 2 -> registerInstructor();
            case 3 -> login();
            case 4 -> viewAllCourses();
            case 5 -> {
                ConsoleUI.printSuccess("Thank you for using E-Learning Platform!");
                System.exit(0);
            }
        }
    }
    
    private void registerStudent() {
        ConsoleUI.printHeader("Student Registration");
        String firstName = ConsoleUI.getStringInput("First Name");
        String lastName = ConsoleUI.getStringInput("Last Name");
        String email = ConsoleUI.getStringInput("Email");
        String password = ConsoleUI.getStringInput("Password");
        
        if (userService.registerStudent(firstName, lastName, email, password)) {
            ConsoleUI.printSuccess("Registration complete! You can now login.");
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void registerInstructor() {
        ConsoleUI.printHeader("Instructor Registration");
        String firstName = ConsoleUI.getStringInput("First Name");
        String lastName = ConsoleUI.getStringInput("Last Name");
        String email = ConsoleUI.getStringInput("Email");
        String password = ConsoleUI.getStringInput("Password");
        String expertise = ConsoleUI.getStringInput("Area of Expertise");
        
        if (userService.registerInstructor(firstName, lastName, email, password, expertise)) {
            ConsoleUI.printSuccess("Registration complete! You can now login.");
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void login() {
        ConsoleUI.printHeader("Login");
        String email = ConsoleUI.getStringInput("Email");
        String password = ConsoleUI.getStringInput("Password");
        
        if (userService.login(email, password)) {
            ConsoleUI.pressEnterToContinue();
        } else {
            ConsoleUI.printError("Login failed!");
            ConsoleUI.pressEnterToContinue();
        }
    }
    
    private void viewAllCourses() {
        ConsoleUI.printHeader("Available Courses");
        List<Course> courses = courseService.getAllCourses();
        
        if (courses.isEmpty()) {
            ConsoleUI.printInfo("No courses available yet.");
        } else {
            for (Course course : courses) {
                System.out.println("\n" + ConsoleUI.BOLD + course.getTitle() + ConsoleUI.RESET);
                System.out.println("ID: " + course.getCourseId());
                System.out.println("Category: " + course.getCategory());
                System.out.println("Level: " + course.getLevel());
                System.out.println("Price: $" + course.getPrice());
                System.out.println("Enrolled: " + course.getEnrollmentCount());
                System.out.println("Rating: " + String.format("%.2f", course.getRating()) + "/5");
                System.out.println("Description: " + course.getDescription());
                ConsoleUI.printLine();
            }
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void showStudentMenu(Student student) {
        ConsoleUI.printHeader("Student Dashboard");
        System.out.println("Welcome, " + ConsoleUI.BOLD + student.getFullName() + ConsoleUI.RESET + "!");
        System.out.println("Enrolled Courses: " + student.getEnrolledCoursesCount());
        System.out.println("Certificates Earned: " + student.getCertificateIds().size());
        System.out.println("Overall Progress: " + String.format("%.2f", student.getTotalCompletionPercentage()) + "%");
        
        String[] options = {
            "Browse Courses",
            "View Enrolled Courses",
            "View Progress",
            "View Certificates",
            "Update Profile",
            "Change Password",
            "Logout"
        };
        ConsoleUI.printMenu(options);
        
        int choice = ConsoleUI.getMenuChoice(options.length);
        
        switch (choice) {
            case 1 -> browseCourses(student);
            case 2 -> viewEnrolledCourses(student);
            case 3 -> viewStudentProgress(student);
            case 4 -> viewStudentCertificates(student);
            case 5 -> updateStudentProfile(student);
            case 6 -> changeStudentPassword(student);
            case 7 -> {
                userService.logout();
                ConsoleUI.pressEnterToContinue();
            }
        }
    }
    
    private void browseCourses(Student student) {
        ConsoleUI.printHeader("Browse Courses");
        List<Course> courses = courseService.getAllCourses();
        
        if (courses.isEmpty()) {
            ConsoleUI.printInfo("No courses available.");
        } else {
            for (int i = 0; i < courses.size(); i++) {
                Course c = courses.get(i);
                System.out.println((i + 1) + ". " + c.getTitle() + " (" + c.getCategory() + ") - $" + c.getPrice());
            }
            
            System.out.println((courses.size() + 1) + ". Back");
            int choice = ConsoleUI.getMenuChoice(courses.size() + 1);
            
            if (choice <= courses.size()) {
                Course selectedCourse = courses.get(choice - 1);
                viewCourseDetails(student, selectedCourse);
            }
        }
    }
    
    private void viewCourseDetails(Student student, Course course) {
        ConsoleUI.printHeader(course.getTitle());
        System.out.println("Course ID: " + course.getCourseId());
        System.out.println("Category: " + course.getCategory());
        System.out.println("Level: " + course.getLevel());
        System.out.println("Duration: " + String.format("%.1f", course.getDuration()) + " hours");
        System.out.println("Price: $" + String.format("%.2f", course.getPrice()));
        System.out.println("Enrolled Students: " + course.getEnrollmentCount());
        System.out.println("Rating: " + String.format("%.2f", course.getRating()) + "/5");
        System.out.println("\nDescription:\n" + course.getDescription());
        System.out.println("\nLectures: " + course.getLectureCount());
        System.out.println("Quizzes: " + course.getQuizCount());
        
        String[] options = {
            student.isEnrolledInCourse(course.getCourseId()) ? "Start Learning" : "Enroll Course",
            "Back"
        };
        ConsoleUI.printMenu(options);
        
        int choice = ConsoleUI.getMenuChoice(options.length);
        
        if (choice == 1) {
            if (student.isEnrolledInCourse(course.getCourseId())) {
                startLearning(student, course);
            } else {
                enrollInCourse(student, course);
            }
        }
    }
    
    private void enrollInCourse(Student student, Course course) {
        if (courseService.enrollStudent(course.getCourseId(), student.getUserId())) {
            student.enrollCourse(course.getCourseId());
            userService.saveUsers();
            ConsoleUI.printSuccess("Successfully enrolled in " + course.getTitle());
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void startLearning(Student student, Course course) {
        ConsoleUI.printHeader("Course: " + course.getTitle());
        
        List<Lecture> lectures = lectureService.getLecturesByCourse(course.getCourseId());
        List<Quiz> quizzes = quizService.getQuizzesByCourse(course.getCourseId());
        
        String[] options = new String[lectures.size() + quizzes.size() + 1];
        int index = 0;
        
        for (Lecture l : lectures) {
            options[index++] = "Lecture " + l.getOrder() + ": " + l.getTitle() + " (" + l.getDuration() + " min)";
        }
        for (Quiz q : quizzes) {
            options[index++] = "Quiz: " + q.getTitle() + " (" + q.getQuestionCount() + " questions)";
        }
        options[index] = "Back";
        
        ConsoleUI.printMenu(options);
        int choice = ConsoleUI.getMenuChoice(options.length);
        
        if (choice <= lectures.size()) {
            watchLecture(student, course, lectures.get(choice - 1));
        } else if (choice <= lectures.size() + quizzes.size()) {
            takeQuiz(student, course, quizzes.get(choice - lectures.size() - 1));
        }
    }
    
    private void watchLecture(Student student, Course course, Lecture lecture) {
        ConsoleUI.printHeader("Lecture: " + lecture.getTitle());
        System.out.println("Duration: " + String.format("%.1f", lecture.getDuration()) + " minutes");
        System.out.println("Video URL: " + lecture.getVideoUrl());
        
        if (lecture.getDescription() != null && !lecture.getDescription().isEmpty()) {
            System.out.println("\nDescription:\n" + lecture.getDescription());
        }
        
        if (!lecture.getResources().isEmpty()) {
            System.out.println("\nResources:");
            for (String res : lecture.getResources()) {
                System.out.println("  • " + res);
            }
        }
        
        boolean markCompleted = ConsoleUI.getYesNoInput("\nMark this lecture as completed?");
        
        if (markCompleted) {
            progressService.markLectureCompleted(student.getUserId(), course.getCourseId(), lecture.getLectureId());
            
            // Calculate and update overall progress
            int totalLectures = lectureService.getLecturesByCourse(course.getCourseId()).size();
            int totalQuizzes = quizService.getQuizzesByCourse(course.getCourseId()).size();
            progressService.calculateOverallProgress(student.getUserId(), course.getCourseId(), 
                                                    totalLectures, totalQuizzes);
            
            ConsoleUI.printSuccess("Lecture marked as completed!");
        }
        
        ConsoleUI.pressEnterToContinue();
    }
    
    private void takeQuiz(Student student, Course course, Quiz quiz) {
        ConsoleUI.printHeader("Quiz: " + quiz.getTitle());
        System.out.println("Questions: " + quiz.getQuestionCount());
        System.out.println("Total Points: " + quiz.getTotalPoints());
        System.out.println("Passing Score: " + quiz.getPassingScore() + "%");
        System.out.println("Time Limit: " + quiz.getTimeLimit() + " minutes");
        
        if (!ConsoleUI.getYesNoInput("\nStart this quiz?")) {
            return;
        }
        
        Map<String, String> answers = new HashMap<>();
        List<Question> questions = quiz.getQuestions();
        
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\n" + ConsoleUI.BOLD + "Question " + (i + 1) + ": " + q.getQuestionText() + ConsoleUI.RESET);
            
            if (q.getType().equals("MULTIPLE_CHOICE")) {
                List<String> options = q.getOptions();
                for (int j = 0; j < options.size(); j++) {
                    System.out.println((j + 1) + ". " + options.get(j));
                }
                int answerChoice = ConsoleUI.getIntInput("Your answer (1-" + options.size() + ")");
                if (answerChoice >= 1 && answerChoice <= options.size()) {
                    answers.put(q.getQuestionId(), options.get(answerChoice - 1));
                }
            } else if (q.getType().equals("TRUE_FALSE")) {
                System.out.println("1. True");
                System.out.println("2. False");
                int answerChoice = ConsoleUI.getIntInput("Your answer (1-2)");
                answers.put(q.getQuestionId(), answerChoice == 1 ? "True" : "False");
            } else {
                String answer = ConsoleUI.getStringInput("Your answer");
                answers.put(q.getQuestionId(), answer);
            }
        }
        
        int score = quizService.calculateQuizScore(quiz.getQuizId(), answers);
        double percentage = (double) score / quiz.getTotalPoints() * 100;
        
        ConsoleUI.printHeader("Quiz Results");
        System.out.println("Score: " + score + "/" + quiz.getTotalPoints() + " points");
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("Passing Score: " + quiz.getPassingScore() + "%");
        
        if (quizService.isQuizPassed(quiz.getQuizId(), score)) {
            ConsoleUI.printSuccess("Congratulations! You passed the quiz!");
        } else {
            ConsoleUI.printWarning("You did not pass. Try again!");
        }
        
        // Record progress
        progressService.submitQuizScore(student.getUserId(), course.getCourseId(), quiz.getQuizId(), (int) percentage);
        
        // Calculate and update overall progress
        int totalLectures = lectureService.getLecturesByCourse(course.getCourseId()).size();
        int totalQuizzes = quizService.getQuizzesByCourse(course.getCourseId()).size();
        progressService.calculateOverallProgress(student.getUserId(), course.getCourseId(), 
                                                totalLectures, totalQuizzes);
        
        ConsoleUI.pressEnterToContinue();
    }
    
    private void viewEnrolledCourses(Student student) {
        ConsoleUI.printHeader("Enrolled Courses");
        List<String> enrolledCourseIds = student.getEnrolledCourseIds();
        
        if (enrolledCourseIds.isEmpty()) {
            ConsoleUI.printInfo("You are not enrolled in any courses yet.");
        } else {
            for (int i = 0; i < enrolledCourseIds.size(); i++) {
                Course course = courseService.getCourseById(enrolledCourseIds.get(i));
                if (course != null) {
                    Progress progress = progressService.getOrCreateProgress(student.getUserId(), course.getCourseId());
                    System.out.println((i + 1) + ". " + course.getTitle() + " - Progress: " + 
                                     String.format("%.1f", progress.getOverallProgress()) + "%");
                }
            }
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void viewStudentProgress(Student student) {
        ConsoleUI.printHeader("My Progress");
        List<Progress> studentProgress = progressService.getProgressByStudent(student.getUserId());
        
        if (studentProgress.isEmpty()) {
            ConsoleUI.printInfo("No progress data yet.");
        } else {
            for (Progress p : studentProgress) {
                Course course = courseService.getCourseById(p.getCourseId());
                if (course != null) {
                    System.out.println("\n" + ConsoleUI.BOLD + course.getTitle() + ConsoleUI.RESET);
                    System.out.println("Progress: " + String.format("%.2f", p.getOverallProgress()) + "%");
                    System.out.println("Lectures Completed: " + p.getCompletedLecturesCount());
                    System.out.println("Quizzes Passed: " + p.getPassedQuizzesCount());
                    System.out.println("Status: " + (p.isCompleted() ? "COMPLETED" : "IN PROGRESS"));
                    ConsoleUI.printLine();
                }
            }
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void viewStudentCertificates(Student student) {
        ConsoleUI.printHeader("My Certificates");
        List<Certificate> certs = certificateService.getCertificatesByStudent(student.getUserId());
        
        if (certs.isEmpty()) {
            ConsoleUI.printInfo("You haven't earned any certificates yet.");
        } else {
            for (Certificate cert : certs) {
                Course course = courseService.getCourseById(cert.getCourseId());
                System.out.println("\n" + ConsoleUI.BOLD + course.getTitle() + ConsoleUI.RESET);
                System.out.println("Certificate Number: " + cert.getCertificateNumber());
                System.out.println("Score: " + String.format("%.2f", cert.getFinalScore()) + "%");
                System.out.println("Grade: " + cert.getGrade());
                System.out.println("Issue Date: " + cert.getIssueDate());
                System.out.println("Expiry Date: " + cert.getExpiryDate());
                System.out.println("Status: " + (cert.isExpired() ? "EXPIRED" : "VALID"));
                ConsoleUI.printLine();
            }
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void updateStudentProfile(Student student) {
        ConsoleUI.printHeader("Update Profile");
        String firstName = ConsoleUI.getStringInput("First Name [" + student.getFirstName() + "]");
        String lastName = ConsoleUI.getStringInput("Last Name [" + student.getLastName() + "]");
        String bio = ConsoleUI.getStringInput("Bio");
        
        userService.updateUserProfile(student.getUserId(), firstName, lastName, bio);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setBio(bio);
        ConsoleUI.printSuccess("Profile updated successfully!");
        ConsoleUI.pressEnterToContinue();
    }
    
    private void changeStudentPassword(Student student) {
        ConsoleUI.printHeader("Change Password");
        String oldPassword = ConsoleUI.getStringInput("Old Password");
        String newPassword = ConsoleUI.getStringInput("New Password");
        
        if (userService.changePassword(student.getUserId(), oldPassword, newPassword)) {
            student.setPassword(newPassword);
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    private void showInstructorMenu(Instructor instructor) {
        ConsoleUI.printHeader("Instructor Dashboard");
        System.out.println("Welcome, " + ConsoleUI.BOLD + instructor.getFullName() + ConsoleUI.RESET + "!");
        System.out.println("Courses Created: " + instructor.getCoursesCount());
        System.out.println("Total Students: " + instructor.getTotalStudents());
        System.out.println("Average Rating: " + String.format("%.2f", instructor.getAverageRating()) + "/5");
        
        String[] options = {
            "Create Course",
            "Manage Courses",
            "View Analytics",
            "Update Profile",
            "Change Password",
            "Logout"
        };
        ConsoleUI.printMenu(options);
        
        int choice = ConsoleUI.getMenuChoice(options.length);
        
        switch (choice) {
            case 1 -> createCourse(instructor);
            case 2 -> manageCourses(instructor);
            case 3 -> viewInstructorAnalytics(instructor);
            case 4 -> updateInstructorProfile(instructor);
            case 5 -> changeInstructorPassword(instructor);
            case 6 -> {
                userService.logout();
                ConsoleUI.pressEnterToContinue();
            }
        }
    }
    
    private void createCourse(Instructor instructor) {
        ConsoleUI.printHeader("Create New Course");
        String title = ConsoleUI.getStringInput("Course Title");
        String description = ConsoleUI.getStringInput("Course Description");
        
        String[] categories = {"Programming", "Design", "Business", "Data Science", "Web Development", "Mobile Development", "Other"};
        System.out.println("Select Category:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }
        int categoryChoice = ConsoleUI.getMenuChoice(categories.length);
        String category = categories[categoryChoice - 1];
        
        double price = ConsoleUI.getDoubleInput("Course Price ($)");
        double duration = ConsoleUI.getDoubleInput("Course Duration (hours)");
        
        String[] levels = {"BEGINNER", "INTERMEDIATE", "ADVANCED"};
        System.out.println("Select Level:");
        for (int i = 0; i < levels.length; i++) {
            System.out.println((i + 1) + ". " + levels[i]);
        }
        int levelChoice = ConsoleUI.getMenuChoice(levels.length);
        String level = levels[levelChoice - 1];
        
        Course course = courseService.createCourse(title, description, instructor.getUserId(), category);
        course.setPrice(price);
        course.setDuration(duration);
        course.setLevel(level);
        courseService.saveCourses();
        
        instructor.createCourse(course.getCourseId());
        userService.saveUsers();
        
        ConsoleUI.printSuccess("Course created! Now add lectures and quizzes.");
        ConsoleUI.pressEnterToContinue();
    }
    
    private void manageCourses(Instructor instructor) {
        ConsoleUI.printHeader("Manage Courses");
        List<Course> courses = courseService.getCoursesByInstructor(instructor.getUserId());
        
        if (courses.isEmpty()) {
            ConsoleUI.printInfo("You haven't created any courses yet.");
        } else {
            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i).getTitle() + " (" + 
                                 courses.get(i).getEnrollmentCount() + " students)");
            }
            System.out.println((courses.size() + 1) + ". Back");
            
            int choice = ConsoleUI.getMenuChoice(courses.size() + 1);
            if (choice <= courses.size()) {
                manageCourseContent(instructor, courses.get(choice - 1));
            }
        }
    }
    
    private void manageCourseContent(Instructor instructor, Course course) {
        ConsoleUI.printHeader("Manage: " + course.getTitle());
        String[] options = {"Add Lecture", "Add Quiz", "View Course Details", "Delete Course", "Back"};
        ConsoleUI.printMenu(options);
        
        int choice = ConsoleUI.getMenuChoice(options.length);
        
        switch (choice) {
            case 1 -> addLecture(course);
            case 2 -> addQuiz(course);
            case 3 -> viewCourseAnalytics(course);
            case 4 -> {
                if (ConsoleUI.getYesNoInput("Are you sure you want to delete this course?")) {
                    courseService.deleteCourse(course.getCourseId());
                }
            }
        }
    }
    
    private void addLecture(Course course) {
        ConsoleUI.printHeader("Add Lecture");
        String title = ConsoleUI.getStringInput("Lecture Title");
        String videoUrl = ConsoleUI.getStringInput("Video URL");
        double duration = ConsoleUI.getDoubleInput("Duration (minutes)");
        int order = ConsoleUI.getIntInput("Lecture Order");
        
        Lecture lecture = lectureService.createLecture(course.getCourseId(), title, videoUrl, duration, order);
        courseService.addLectureToCourse(course.getCourseId(), lecture.getLectureId());
        
        ConsoleUI.printSuccess("Lecture added successfully!");
        ConsoleUI.pressEnterToContinue();
    }
    
    private void addQuiz(Course course) {
        ConsoleUI.printHeader("Add Quiz");
        String title = ConsoleUI.getStringInput("Quiz Title");
        String description = ConsoleUI.getStringInput("Quiz Description");
        
        Quiz quiz = quizService.createQuiz(course.getCourseId(), title, description);
        
        // Add questions
        boolean addMore = true;
        while (addMore) {
            String questionText = ConsoleUI.getStringInput("Question");
            System.out.println("1. Multiple Choice");
            System.out.println("2. True/False");
            int type = ConsoleUI.getMenuChoice(2);
            
            String questionType = type == 1 ? "MULTIPLE_CHOICE" : "TRUE_FALSE";
            String questionId = IDGenerator.generateQuestionId();
            Question question = new Question(questionId, questionText, questionType);
            
            if (type == 1) {
                System.out.println("Enter options (enter empty to finish):");
                int optionNum = 1;
                while (true) {
                    String option = ConsoleUI.getStringInput("Option " + optionNum + "");
                    if (option.isEmpty()) break;
                    question.addOption(option);
                    optionNum++;
                }
                int correctIndex = ConsoleUI.getIntInput("Correct option number");
                if (correctIndex > 0 && correctIndex <= question.getOptions().size()) {
                    question.setCorrectAnswer(question.getOptions().get(correctIndex - 1));
                }
            } else {
                System.out.println("1. True");
                System.out.println("2. False");
                int answer = ConsoleUI.getMenuChoice(2);
                question.setCorrectAnswer(answer == 1 ? "True" : "False");
                question.addOption("True");
                question.addOption("False");
            }
            
            int points = ConsoleUI.getIntInput("Points for this question");
            question.setPoints(points);
            
            quizService.addQuestionToQuiz(quiz.getQuizId(), question);
            
            addMore = ConsoleUI.getYesNoInput("\nAdd another question?");
        }
        
        courseService.addQuizToCourse(course.getCourseId(), quiz.getQuizId());
        ConsoleUI.printSuccess("Quiz added successfully!");
        ConsoleUI.pressEnterToContinue();
    }
    
    private void viewCourseAnalytics(Course course) {
        ConsoleUI.printHeader("Course Analytics: " + course.getTitle());
        System.out.println("Total Enrolled: " + course.getEnrollmentCount());
        System.out.println("Total Lectures: " + course.getLectureCount());
        System.out.println("Total Quizzes: " + course.getQuizCount());
        System.out.println("Course Rating: " + String.format("%.2f", course.getRating()) + "/5");
        System.out.println("Average Progress: " + String.format("%.2f", progressService.getAverageProgress(course.getCourseId())) + "%");
        System.out.println("Completion Rate: " + String.format("%.2f", progressService.getCompletionRate(course.getCourseId())) + "%");
        ConsoleUI.pressEnterToContinue();
    }
    
    private void viewInstructorAnalytics(Instructor instructor) {
        ConsoleUI.printHeader("Analytics Dashboard");
        List<Course> courses = courseService.getCoursesByInstructor(instructor.getUserId());
        
        int totalStudents = courses.stream().mapToInt(Course::getEnrollmentCount).sum();
        int totalCourses = courses.size();
        double averageRating = courses.isEmpty() ? 0 : courses.stream()
                .mapToDouble(Course::getRating).average().orElse(0);
        
        System.out.println("Total Courses: " + totalCourses);
        System.out.println("Total Students Enrolled: " + totalStudents);
        System.out.println("Average Course Rating: " + String.format("%.2f", averageRating) + "/5");
        System.out.println("Total Certificates Issued: " + certificateService.getTotalCertificatesIssued());
        System.out.println("Total Lectures: " + lectureService.getAllLectures().stream()
                .filter(l -> courses.stream().anyMatch(c -> c.getCourseId().equals(l.getCourseId())))
                .count());
        
        ConsoleUI.pressEnterToContinue();
    }
    
    private void updateInstructorProfile(Instructor instructor) {
        ConsoleUI.printHeader("Update Profile");
        String firstName = ConsoleUI.getStringInput("First Name [" + instructor.getFirstName() + "]");
        String lastName = ConsoleUI.getStringInput("Last Name [" + instructor.getLastName() + "]");
        String expertise = ConsoleUI.getStringInput("Expertise");
        
        userService.updateUserProfile(instructor.getUserId(), firstName, lastName, "");
        instructor.setFirstName(firstName);
        instructor.setLastName(lastName);
        instructor.setExpertise(expertise);
        userService.saveUsers();
        
        ConsoleUI.printSuccess("Profile updated successfully!");
        ConsoleUI.pressEnterToContinue();
    }
    
    private void changeInstructorPassword(Instructor instructor) {
        ConsoleUI.printHeader("Change Password");
        String oldPassword = ConsoleUI.getStringInput("Old Password");
        String newPassword = ConsoleUI.getStringInput("New Password");
        
        if (userService.changePassword(instructor.getUserId(), oldPassword, newPassword)) {
            instructor.setPassword(newPassword);
        }
        ConsoleUI.pressEnterToContinue();
    }
    
    public static void main(String[] args) {
        try {
            ELearningApp app = new ELearningApp();
            app.start();
        } catch (Exception e) {
            ConsoleUI.printError("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
