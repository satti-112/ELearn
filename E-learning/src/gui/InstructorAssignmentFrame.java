package gui;

import model.Course;
import model.Assignment;
import service.DataService;

import javax.swing.*;
import java.awt.*;
import java.util.UUID;

public class InstructorAssignmentFrame extends JFrame {
    private Course course;
    private DataService dataService;

    public InstructorAssignmentFrame(Course course, DataService dataService) {
        this.course = course;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Create Assignment for " + course.getTitle());
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10,10));
        JPanel form = new JPanel(new GridLayout(3,1,5,5));
        JTextField title = new JTextField();
        JTextArea desc = new JTextArea(4, 20);

        form.add(new JLabel("Title:")); form.add(title);
        form.add(new JLabel("Description:")); form.add(new JScrollPane(desc));

        JButton create = new JButton("Create Assignment");
        create.addActionListener(e -> {
            try {
                String t = title.getText().trim();
                String d = desc.getText().trim();
                if (t.isEmpty() || d.isEmpty()) { JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE); return; }
                String aid = "assign_" + UUID.randomUUID().toString().substring(0,8);
                Assignment a = new Assignment(aid, t, d, "No due date");
                dataService.addAssignment(course.getCourseId(), a);
                JOptionPane.showMessageDialog(this, "Assignment created", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        main.add(form, BorderLayout.CENTER);
        main.add(create, BorderLayout.SOUTH);
        add(main);
    }
}
