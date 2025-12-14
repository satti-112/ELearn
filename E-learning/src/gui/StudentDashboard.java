package gui;

import model.Course;
import model.Student;
import service.DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentDashboard extends JFrame {
    private Student student;
    private DataService dataService;
    private JTable courseTable;

    public StudentDashboard(Student student, DataService dataService) {
        this.student = student;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Dashboard - Welcome " + student.getUsername());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Header ---
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("My Enrolled Courses");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // --- Center: Course List Table ---
        String[] columns = {"Course ID", "Course Title", "Category", "Difficulty"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };

        // Populate table (Assuming dataService has a way to get courses for a student)
        // For now, we list ALL courses for demonstration
        List<Course> courses = dataService.getAllCourses();
        for (Course c : courses) {
            model.addRow(new Object[]{c.getCourseId(), c.getTitle(), c.getCategory(), });
        }

        courseTable = new JTable(model);
        courseTable.setRowHeight(25);
        courseTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(courseTable), BorderLayout.CENTER);

        // --- Bottom: Action Buttons ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton openCourseBtn = new JButton("Start Learning");
        JButton refreshBtn = new JButton("Refresh List");

        openCourseBtn.setBackground(new Color(60, 179, 113));
        openCourseBtn.setForeground(Color.WHITE);

        openCourseBtn.addActionListener(e -> openSelectedCourse());

        JButton browseBtn = new JButton("Browse Courses");
        browseBtn.addActionListener(e -> new BrowseCoursesFrame(student, dataService, this).setVisible(true));
        buttonPanel.add(browseBtn);
        
        JButton certBtn = new JButton("My Certificates");
        certBtn.addActionListener(e -> new CertificateListFrame((Student) student, dataService).setVisible(true));
        buttonPanel.add(certBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(openCourseBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void openSelectedCourse() {
        try {
            int selectedRow = courseTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course to continue.", "No Course Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Get the course ID from the selected row (Column 0)
            String courseId = (String) courseTable.getValueAt(selectedRow, 0);

            // Find the actual Course object
            Course selectedCourse = null;
            for (Course c : dataService.getAllCourses()) {
                if (c.getCourseId().equals(courseId)) {
                    selectedCourse = c;
                    break;
                }
            }

            if (selectedCourse != null) {
                // OPEN THE COURSE VIEWER WINDOW
                new CourseDetailFrame((Student) student, selectedCourse, dataService).setVisible(true);
                // Optional: this.dispose(); // Close dashboard if you want
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}