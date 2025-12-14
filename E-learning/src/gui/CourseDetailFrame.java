package gui;

import model.*;
import service.DataService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class CourseDetailFrame extends JFrame {
    private Student student;
    private Course course;
    private DataService dataService;
    private JProgressBar progressBar;

    public CourseDetailFrame(Student student, Course course, DataService dataService) {
        this.student = student;
        this.course = course;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Course: " + course.getTitle());
        setSize(700, 500);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10,10));

        // Top: title and progress
        JPanel top = new JPanel(new BorderLayout());
        JLabel title = new JLabel(course.getTitle(), JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        top.add(title, BorderLayout.NORTH);

        progressBar = new JProgressBar(0, 100);
        progressBar.setValue((int) student.getProgress(course.getCourseId()));
        progressBar.setStringPainted(true);
        top.add(progressBar, BorderLayout.SOUTH);

        main.add(top, BorderLayout.NORTH);

        // Center: modules / quizzes / assignments
        JPanel center = new JPanel(new GridLayout(1,3,10,10));

        // Modules
        DefaultListModel<String> modModel = new DefaultListModel<>();
        for (Module m : course.getModules()) modModel.addElement(m.getTitle() + " (" + m.getDuration() + " min)");
        JList<String> modList = new JList<>(modModel);
        center.add(new JScrollPane(modList));

        // Quizzes
        DefaultListModel<String> quizModel = new DefaultListModel<>();
        for (Quiz q : course.getQuizzes()) quizModel.addElement(q.getTitle());
        JList<String> quizList = new JList<>(quizModel);
        JPanel quizPanel = new JPanel(new BorderLayout());
        quizPanel.add(new JLabel("Quizzes"), BorderLayout.NORTH);
        quizPanel.add(new JScrollPane(quizList), BorderLayout.CENTER);
        JButton takeQuiz = new JButton("Take Selected Quiz");
        takeQuiz.addActionListener(e -> {
            int idx = quizList.getSelectedIndex();
            if (idx >= 0) {
                Quiz q = course.getQuizzes().get(idx);
                new QuizFrame(student, course, q, dataService).setVisible(true);
                updateProgress();
            }
        });
        quizPanel.add(takeQuiz, BorderLayout.SOUTH);
        center.add(quizPanel);

        // Assignments
        DefaultListModel<model.Assignment> assignModel = new DefaultListModel<>();
        List<model.Assignment> assigns = dataService.getAssignmentsForCourse(course.getCourseId());
        for (model.Assignment a : assigns) assignModel.addElement(a);
        JList<model.Assignment> assignList = new JList<>(assignModel);
        assignList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> new JLabel(value.getTitle()));
        JPanel assignPanel = new JPanel(new BorderLayout());
        assignPanel.add(new JLabel("Assignments"), BorderLayout.NORTH);
        assignPanel.add(new JScrollPane(assignList), BorderLayout.CENTER);
        JButton submitAssign = new JButton("Submit Assignment");
        submitAssign.addActionListener(e -> {
            int idx = assignList.getSelectedIndex();
            if (idx >= 0) {
                model.Assignment a = assignModel.get(idx);
                new AssignmentFrame(student, course.getCourseId(), a, dataService).setVisible(true);
            }
        });
        assignPanel.add(submitAssign, BorderLayout.SOUTH);
        center.add(assignPanel);

        main.add(center, BorderLayout.CENTER);

        add(main);
    }

    public void updateProgress() {
        progressBar.setValue((int) student.getProgress(course.getCourseId()));
    }
}
