package gui;

import model.Course;
import model.Student;
import service.DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BrowseCoursesFrame extends JFrame {
    private Student student;
    private DataService dataService;
    private StudentDashboard parent;

    public BrowseCoursesFrame(Student student, DataService dataService, StudentDashboard parent) {
        this.student = student;
        this.dataService = dataService;
        this.parent = parent;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Browse Courses");
        setSize(700, 400);
        setLocationRelativeTo(null);

        String[] columns = {"Course ID", "Title", "Category", "Duration", "Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable table = new JTable(model);
        for (Course c : dataService.getAllCourses()) {
            model.addRow(new Object[]{c.getCourseId(), c.getTitle(), c.getCategory(), c.getTotalDuration() + " min", c.getPrice() == 0 ? "Free" : "$" + c.getPrice()});
        }

        JButton enrollBtn = new JButton("Enroll Selected");
        enrollBtn.addActionListener(e -> {
            try {
                int sel = table.getSelectedRow();
                if (sel < 0) { JOptionPane.showMessageDialog(this, "Select a course to enroll", "Error", JOptionPane.ERROR_MESSAGE); return; }
                String courseId = (String) model.getValueAt(sel, 0);
                Course chosen = null;
                for (Course c : dataService.getAllCourses()) if (c.getCourseId().equals(courseId)) { chosen = c; break; }
                if (chosen != null) {
                    dataService.enrollStudentInCourse(student, chosen);
                    JOptionPane.showMessageDialog(this, "Enrolled in " + chosen.getTitle(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    parent.revalidate();
                    parent.repaint();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(enrollBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
