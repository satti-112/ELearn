# E-Learning Platform - Quick Start Guide

## 🚀 Getting Started in 5 Minutes

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command line terminal
- ~50 MB free disk space

### Step 1: Navigate to Project Directory
```bash
cd "d:\study material\Semseter No 2\OOP\labs\ELearn"
```

### Step 2: Compile the Application
Run the build script:

**Windows:**
```bash
build_and_run.bat
```

**Linux/Mac:**
```bash
bash build_and_run.sh
```

Or compile manually:
```bash
javac -d out src/models/*.java src/services/*.java src/utils/*.java src/ui/*.java ELearningApp.java
```

### Step 3: Run the Application
If using build script, it will run automatically.

Otherwise:
```bash
java -cp out ELearningApp
```

## 📚 First-Time User Walkthrough

### As a Student

1. **Register (if first time)**
   - Select option `1. Register as Student`
   - Enter: First name, Last name, Email, Password
   - Your account is created!

2. **Login**
   - Select option `3. Login`
   - Enter your email and password
   - Welcome to your dashboard!

3. **Explore Courses**
   - From main menu, select `1. Browse Courses`
   - View available courses
   - Select a course to see details
   - Click `Enroll Course` to get started

4. **Start Learning**
   - Go to `Enrolled Courses`
   - Select a course
   - Watch lectures and take quizzes
   - Your progress is automatically tracked

5. **Track Progress**
   - Visit `View Progress` anytime
   - See completion percentage
   - Check quiz scores
   - View earned certificates

### As an Instructor

1. **Register**
   - Select option `2. Register as Instructor`
   - Enter: First name, Last name, Email, Password, Area of Expertise
   - Account created!

2. **Create Your First Course**
   - Login with your credentials
   - Select `1. Create Course`
   - Fill in course details
   - Set price, duration, and level

3. **Add Content**
   - Select `2. Manage Courses`
   - Choose your course
   - Select `1. Add Lecture`
   - Add video URL and details
   - Repeat for multiple lectures

4. **Create Assessments**
   - In course management
   - Select `2. Add Quiz`
   - Add questions with answers
   - Set passing score and time limit

5. **Monitor Analytics**
   - Select `3. View Analytics`
   - See student enrollment
   - Track course ratings
   - Check completion rates

## 🔑 Default Test Accounts (After Sample Data)

To generate sample test data, compile and run:
```bash
javac -d out SampleDataGenerator.java models/*.java services/*.java utils/*.java
java -cp out SampleDataGenerator
```

Then use these credentials:
- **Student**: john@example.com / password123
- **Instructor**: dr.chen@example.com / password123

## 📁 Project Structure

```
ELearn/
├── src/
│   ├── models/           # Data classes
│   ├── services/         # Business logic
│   ├── utils/           # Utilities
│   └── ui/              # Console UI
├── out/                 # Compiled classes
├── data/                # Stored data files
├── ELearningApp.java    # Main application
├── README.md            # Full documentation
├── DOCUMENTATION.md     # Technical details
└── build_and_run.bat    # Build script
```

## 🎯 Common Tasks

### Register a New User
```
Main Menu → 1 (Student) or 2 (Instructor) → Enter details
```

### Enroll in a Course
```
Student Dashboard → 1. Browse Courses → Select course → Enroll
```

### Watch a Lecture
```
Student Dashboard → 2. View Enrolled Courses → Select course → Select lecture
```

### Take a Quiz
```
Student Dashboard → 2. View Enrolled Courses → Select course → Select quiz
→ Answer all questions → View results
```

### Create a Course
```
Instructor Dashboard → 1. Create Course → Enter details → Confirm
```

### Add Lecture
```
Instructor Dashboard → 2. Manage Courses → Select course → 1. Add Lecture
→ Enter video URL and details
```

### Add Quiz
```
Instructor Dashboard → 2. Manage Courses → Select course → 2. Add Quiz
→ Add questions one by one
```

### Check Your Progress
```
Student Dashboard → 3. View Progress
```

### View Certificates
```
Student Dashboard → 4. View Certificates
```

### Verify Certificate
```
Login → View Certificates → See certificate details
```

## ⚙️ File Structure After First Run

After running the application, the `data/` folder will contain:

```
data/
├── users.dat          # User profiles
├── courses.dat        # Course definitions
├── lectures.dat       # Video lectures
├── quizzes.dat        # Quiz content
├── progress.dat       # Student progress
└── certificates.dat   # Issued certificates
```

These are binary files created by Java serialization.

## 🔍 Troubleshooting

### Problem: Compilation Error
**Solution**: Ensure JDK is installed and in PATH
```bash
java -version
```

### Problem: "Class not found" Error
**Solution**: Compile all files first
```bash
javac -d out src/models/*.java src/services/*.java src/utils/*.java src/ui/*.java ELearningApp.java
```

### Problem: Cannot find video URL
**Solution**: Video URLs are just stored as text - they don't need to actually exist for testing

### Problem: Data not saving
**Solution**: Ensure `data/` folder exists
```bash
mkdir data
```

### Problem: Cannot login
**Solution**: Check exact email and password (case-sensitive)

## 🎓 Learning Path Suggestion

### Week 1: Explore Features
- Register as both student and instructor
- Create a test course with lectures
- Enroll as student and complete course

### Week 2: Advanced Features
- Create multiple courses
- Add quizzes with various question types
- Test progress tracking
- Generate and verify certificates

### Week 3: Code Review
- Read the source code
- Understand class relationships
- Study service layer architecture
- Review OOP implementations

## 📊 Key Features Checklist

- ✅ User Registration (Student & Instructor)
- ✅ User Authentication
- ✅ Profile Management
- ✅ Course Creation & Management
- ✅ Video Lecture Content
- ✅ Quiz System with Automatic Grading
- ✅ Progress Tracking
- ✅ Certificate Generation
- ✅ Analytics Dashboard
- ✅ Data Persistence
- ✅ Role-Based Access Control
- ✅ Input Validation

## 🚀 Next Steps

1. **Test All Features**: Complete the full student/instructor workflows
2. **Review Code**: Study the source code to understand OOP patterns
3. **Modify**: Make changes to test different scenarios
4. **Enhance**: Add new features like discussion forums, peer reviews
5. **Deploy**: Adapt to web framework or database backend

## 📞 Support

For issues or questions:
1. Check README.md for detailed documentation
2. Review DOCUMENTATION.md for technical details
3. Check source code comments for implementation details
4. Review error messages for guidance

## ✨ Tips & Tricks

- **Bulk Test**: Use SampleDataGenerator to populate test data quickly
- **Testing Certificates**: Complete a course to automatically generate certificate
- **Analytics**: View instructor dashboard to see all course statistics
- **Password Reset**: Use "Change Password" to test authentication
- **Multiple Enrollments**: Enroll in different courses to test progress tracking

## 🎉 You're Ready!

You now have a fully functional e-learning platform. Start exploring and learning!

---

**Version**: 1.0  
**Last Updated**: December 2025
