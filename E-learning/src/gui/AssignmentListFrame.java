package gui;

import model.Assignment;
import model.Course;
import model.Student;
import service.DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AssignmentListFrame extends JFrame {
    private Student student;
    private Course course;
    private DataService dataService;

    public AssignmentListFrame(Student student, Course course, DataService dataService) {
        this.student = student;
        this.course = course;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Assignments - " + course.getTitle());
        setSize(500, 400);
        setLocationRelativeTo(null);

        String[] cols = {"Assignment ID", "Title", "Due"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable table = new JTable(model);
        for (Assignment a : dataService.getAssignmentsForCourse(course.getCourseId())) {
            model.addRow(new Object[]{a.getAssignmentId(), a.getTitle(), a.getDueDate()});
        }

        JButton submitBtn = new JButton("Submit Selected");
        submitBtn.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel < 0) { JOptionPane.showMessageDialog(this, "Select an assignment", "Error", JOptionPane.ERROR_MESSAGE); return; }
            String aid = (String) model.getValueAt(sel, 0);
            Assignment chosen = null;
            for (Assignment a : dataService.getAssignmentsForCourse(course.getCourseId())) if (a.getAssignmentId().equals(aid)) { chosen = a; break; }
            if (chosen != null) new AssignmentFrame(student, course.getCourseId(), chosen, dataService).setVisible(true);
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(submitBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
