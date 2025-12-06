# E-Learning Platform - Java Console Application

## Overview
A comprehensive, object-oriented e-learning platform developed in Java as a console-based application. This project demonstrates advanced OOP concepts including inheritance, polymorphism, encapsulation, and abstraction.

## Features

### 1. **User Management**
- Student registration and login
- Instructor registration and login
- User profile management
- Password management
- Role-based authentication

### 2. **Course Management**
- Create courses (Instructor)
- Browse available courses
- Enroll/unenroll courses (Student)
- Course categories, levels, and pricing
- Course duration tracking

### 3. **Video Lectures**
- Add lectures to courses
- Track lecture completion
- Lecture resources and transcripts
- Lecture ordering and duration tracking

### 4. **Quiz System**
- Create multiple quizzes per course
- Multiple question types (Multiple Choice, True/False, Short Answer)
- Automatic scoring
- Passing score thresholds
- Time limits and attempt limits
- Detailed explanations

### 5. **Progress Tracking**
- Track lectures completed
- Monitor quiz attempts and scores
- Calculate overall course progress
- Course completion status
- Student engagement metrics

### 6. **Certification System**
- Automatic certificate generation upon completion
- Certificate validation and expiration
- Unique certificate numbers
- Grade assignment based on scores
- Certificate management

### 7. **Analytics Dashboard**
- Instructor analytics (students enrolled, course ratings, certificates issued)
- Course analytics (enrollment, completion rates, student progress)
- Student progress dashboard

## Project Structure

```
ELearn/
├── src/
│   ├── models/
│   │   ├── User.java              # Abstract base user class
│   │   ├── Student.java           # Student model
│   │   ├── Instructor.java        # Instructor model
│   │   ├── Course.java            # Course model
│   │   ├── Lecture.java           # Video lecture model
│   │   ├── Question.java          # Quiz question model
│   │   ├── Quiz.java              # Quiz model
│   │   ├── Progress.java          # Progress tracking model
│   │   └── Certificate.java       # Certificate model
│   ├── services/
│   │   ├── UserService.java       # User management service
│   │   ├── CourseService.java     # Course management service
│   │   ├── LectureService.java    # Lecture management service
│   │   ├── QuizService.java       # Quiz management service
│   │   ├── ProgressService.java   # Progress tracking service
│   │   └── CertificateService.java # Certificate service
│   ├── utils/
│   │   ├── FileManager.java       # Serialization/file operations
│   │   ├── IDGenerator.java       # ID generation utility
│   │   └── ValidationUtil.java    # Input validation
│   └── ui/
│       └── ConsoleUI.java         # Console user interface helper
├── ELearningApp.java              # Main application class
├── data/                          # Data persistence folder
└── README.md                       # This file
```

## OOP Concepts Implemented

### 1. **Inheritance**
- `User` abstract class with `Student` and `Instructor` subclasses
- Polymorphic behavior through role-based menu systems

### 2. **Encapsulation**
- Private fields with public getter/setter methods
- Service layers for data access and business logic
- Data persistence abstraction

### 3. **Polymorphism**
- Abstract `User` class with method overriding
- Role-based menu selection (Student vs Instructor)
- Method overloading in utility classes

### 4. **Abstraction**
- Abstract `User` class
- Service layer abstractions
- File management abstraction

### 5. **Collections**
- ArrayList for dynamic lists
- HashMap for data storage and lookup
- HashSet for tracking completed lectures
- Collections with streams for filtering and aggregation

## Compilation Instructions

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal or IDE (Visual Studio Code, IntelliJ IDEA, Eclipse)

### Compile from Command Line

1. Navigate to the project root directory:
```bash
cd "d:\study material\Semseter No 2\OOP\labs\ELearn"
```

2. Create output directory:
```bash
mkdir out
```

3. Compile all Java files:
```bash
javac -d out src/models/*.java src/services/*.java src/utils/*.java src/ui/*.java ELearningApp.java
```

## Execution Instructions

### Run the Application

From the project root directory:
```bash
java -cp out ELearningApp
```

### Using IDE

If using an IDE like Visual Studio Code with Java Extension Pack:
1. Open the project folder
2. Right-click on `ELearningApp.java`
3. Select "Run" or press F5

## Usage Guide

### For Students

1. **Register**
   - Select "Register as Student"
   - Enter your details
   - Login with your credentials

2. **Enroll in Courses**
   - Browse available courses
   - Select a course and enroll
   - View course content

3. **Watch Lectures**
   - Navigate to enrolled course
   - Select a lecture to watch
   - Mark as completed to track progress

4. **Take Quizzes**
   - Select quiz from course
   - Answer all questions
   - View results and score

5. **View Progress & Certificates**
   - Check overall progress percentage
   - Download earned certificates
   - Verify certificate authenticity

### For Instructors

1. **Register**
   - Select "Register as Instructor"
   - Enter expertise area
   - Login with credentials

2. **Create Courses**
   - Select "Create Course"
   - Provide course details
   - Set difficulty level and pricing

3. **Add Content**
   - Add lectures with video URLs
   - Create quizzes with questions
   - Set passing scores and time limits

4. **Monitor Analytics**
   - View student enrollment
   - Check course ratings
   - Monitor completion rates

## Data Persistence

The application uses Java serialization to persist data:

- `users.dat` - All user accounts and profiles
- `courses.dat` - Course information
- `lectures.dat` - Lecture content
- `quizzes.dat` - Quiz questions and settings
- `progress.dat` - Student progress tracking
- `certificates.dat` - Issued certificates

All data is automatically saved to the `data/` folder.

## Sample Test Data

To test the application, you can:

1. Register a student account
2. Register an instructor account
3. Create a test course with the instructor
4. Add lectures and quizzes
5. Enroll as a student and complete the course

## Key Classes and Methods

### User Service
```java
- registerStudent(String firstName, String lastName, String email, String password)
- registerInstructor(String firstName, String lastName, String email, String password, String expertise)
- login(String email, String password)
- logout()
- getUserById(String userId)
- updateUserProfile(String userId, String firstName, String lastName, String bio)
```

### Course Service
```java
- createCourse(String title, String description, String instructorId, String category)
- getCourseById(String courseId)
- enrollStudent(String courseId, String studentId)
- getCoursesByInstructor(String instructorId)
- getCoursesByCategory(String category)
```

### Quiz Service
```java
- createQuiz(String courseId, String title, String description)
- addQuestionToQuiz(String quizId, Question question)
- calculateQuizScore(String quizId, Map<String, String> answers)
- isQuizPassed(String quizId, int score)
```

### Progress Service
```java
- getOrCreateProgress(String studentId, String courseId)
- markLectureCompleted(String studentId, String courseId, String lectureId)
- submitQuizScore(String studentId, String courseId, String quizId, int score)
- calculateOverallProgress(String studentId, String courseId, int totalLectures, int totalQuizzes)
```

### Certificate Service
```java
- generateCertificate(String studentId, String courseId, double finalScore, String grade)
- getCertificatesByStudent(String studentId)
- verifyCertificate(String certificateNumber)
- revokeCertificate(String certificateId)
```

## Error Handling

- Email validation with regex pattern
- Password strength requirements
- Input validation for scores and numeric values
- File operation error handling
- Graceful error messages for user guidance

## Future Enhancements

- Database integration (MySQL, PostgreSQL)
- Web-based UI (Spring Boot, JSF)
- Real video streaming
- Email notifications
- Advanced analytics and reporting
- Mobile app version
- Payment gateway integration
- Discussion forums
- Peer review system

## Technologies Used

- **Java 8+** - Core language
- **Object-Oriented Programming** - Design principles
- **Java Serialization** - Data persistence
- **Collections Framework** - Data structures
- **File I/O** - Data storage

## Author Notes

This project demonstrates comprehensive OOP implementation with real-world e-learning features. It serves as an excellent foundation for learning Java, OOP concepts, and software design patterns.

## License

This project is provided for educational purposes.

---

**Happy Learning!** 📚
