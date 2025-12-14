package gui;

import model.*;
import service.DataService;
import javax.swing.*;
import java.awt.*;

public class AssignmentFrame extends JFrame {
    private Student student;
    private String courseId;
    private model.Assignment assignment;
    private DataService dataService;

    public AssignmentFrame(Student student, String courseId, model.Assignment assignment, DataService dataService) {
        this.student = student;
        this.courseId = courseId;
        this.assignment = assignment;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Assignment: " + assignment.getTitle());
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10,10));
        JTextArea desc = new JTextArea(assignment.getDescription());
        desc.setEditable(false);
        main.add(new JScrollPane(desc), BorderLayout.NORTH);

        JTextArea submission = new JTextArea();
        main.add(new JScrollPane(submission), BorderLayout.CENTER);

        JButton submit = new JButton("Submit");
        submit.addActionListener(e -> {
            try {
                String text = submission.getText().trim();
                if (text.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter your submission text", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                boolean ok = dataService.submitAssignment(student, courseId, assignment.getAssignmentId(), text);
                if (ok) JOptionPane.showMessageDialog(this, "Submission saved", "Success", JOptionPane.INFORMATION_MESSAGE);
                else JOptionPane.showMessageDialog(this, "Submission failed", "Error", JOptionPane.ERROR_MESSAGE);
                this.dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        main.add(submit, BorderLayout.SOUTH);

        add(main);
    }
}
