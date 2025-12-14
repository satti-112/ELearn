package gui;

import model.Course;
import model.Quiz;
import model.Student;
import service.DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class QuizListFrame extends JFrame {
    private Student student;
    private Course course;
    private DataService dataService;

    public QuizListFrame(Student student, Course course, DataService dataService) {
        this.student = student;
        this.course = course;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Quizzes - " + course.getTitle());
        setSize(500, 400);
        setLocationRelativeTo(null);

        String[] cols = {"Quiz ID", "Title", "Passing (%)", "Time Limit"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable table = new JTable(model);
        for (Quiz q : course.getQuizzes()) {
            model.addRow(new Object[]{q.getQuizId(), q.getTitle(), q.getPassingScore(), q.getTimeLimit() + " min"});
        }

        final JLabel statusLabel = new JLabel("");
        if (model.getRowCount() == 0) statusLabel.setText("No quizzes available — create one with 'Create New Quiz'.");
        add(statusLabel, BorderLayout.NORTH);

        JButton takeBtn = new JButton("Take Selected Quiz");
        takeBtn.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel < 0) { JOptionPane.showMessageDialog(this, "Select a quiz", "Error", JOptionPane.ERROR_MESSAGE); return; }
            String qid = (String) model.getValueAt(sel, 0);
            Quiz chosen = null;
            for (Quiz q : course.getQuizzes()) if (q.getQuizId().equals(qid)) { chosen = q; break; }
            if (chosen != null) {
                new QuizFrame(student, course, chosen, dataService).setVisible(true);
            }
        });

        JButton editBtn = new JButton("Edit Selected Quiz");
        editBtn.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel < 0) { JOptionPane.showMessageDialog(this, "Select a quiz to edit", "Error", JOptionPane.ERROR_MESSAGE); return; }
            String qid = (String) model.getValueAt(sel, 0);
            Quiz chosen = null;
            for (Quiz q : course.getQuizzes()) if (q.getQuizId().equals(qid)) { chosen = q; break; }
            if (chosen != null) {
                new QuizEditorFrame(student, course, chosen, dataService).setVisible(true);
            }
        });

        JButton createBtn = new JButton("Create New Quiz");
        createBtn.addActionListener(e -> {
            JTextField titleField = new JTextField();
            JTextField passingField = new JTextField("60");
            JTextField timeField = new JTextField("15");
            JPanel p = new JPanel(new GridLayout(0,1));
            p.add(new JLabel("Quiz Title:")); p.add(titleField);
            p.add(new JLabel("Passing %:")); p.add(passingField);
            p.add(new JLabel("Time limit (min):")); p.add(timeField);
            int res = JOptionPane.showConfirmDialog(this, p, "Create Quiz", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (res != JOptionPane.OK_OPTION) return;
            try {
                String id = "quiz_" + System.currentTimeMillis();
                String title = titleField.getText().trim();
                double pass = Double.parseDouble(passingField.getText().trim());
                int tm = Integer.parseInt(timeField.getText().trim());
                Quiz q = new Quiz(id, title, "", pass, tm);
                if (dataService.addQuizToCourse(course.getCourseId(), q)) {
                    model.addRow(new Object[]{q.getQuizId(), q.getTitle(), q.getPassingScore(), q.getTimeLimit() + " min"});
                    statusLabel.setText("");
                    JOptionPane.showMessageDialog(this, "Quiz created.", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> {
            table.setModel(model);
            model.setRowCount(0);
            for (Quiz q : course.getQuizzes()) {
                model.addRow(new Object[]{q.getQuizId(), q.getTitle(), q.getPassingScore(), q.getTimeLimit() + " min"});
            }
            if (model.getRowCount() == 0) statusLabel.setText("No quizzes available — create one with 'Create New Quiz'."); else statusLabel.setText("");
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(createBtn);
        bottom.add(refreshBtn);
        bottom.add(editBtn);
        bottom.add(takeBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
