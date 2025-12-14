package gui;

import model.Course;
import model.Question;
import model.Quiz;
import model.Student;
import service.DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.UUID;

public class QuizEditorFrame extends JFrame {
    private Student student;
    private Course course;
    private Quiz quiz;
    private DataService dataService;
    private DefaultTableModel tableModel;

    public QuizEditorFrame(Student student, Course course, Quiz quiz, DataService dataService) {
        this.student = student;
        this.course = course;
        this.quiz = quiz;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Edit Quiz - " + quiz.getTitle());
        setSize(700, 400);
        setLocationRelativeTo(null);

        String[] cols = {"Question ID", "Text", "Points", "CorrectIdx"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable table = new JTable(tableModel);
        refreshTable();

        JButton addBtn = new JButton("Add Question");
        addBtn.addActionListener(e -> openAddDialog());

        JButton importBtn = new JButton("Import Questions");
        importBtn.addActionListener(e -> openImportDialog());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(importBtn);
        bottom.add(addBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Question q : quiz.getQuestions()) {
            tableModel.addRow(new Object[]{q.getQuestionId(), q.getQuestionText(), q.getPoints(), q.getCorrectOptionIndex()});
        }
    }

    private void openAddDialog() {
        JPanel p = new JPanel(new GridLayout(0,1));
        JTextField text = new JTextField();
        JTextField points = new JTextField("10");
        JTextField correct = new JTextField("0");
        JTextField opt1 = new JTextField();
        JTextField opt2 = new JTextField();
        JTextField opt3 = new JTextField();
        JTextField opt4 = new JTextField();

        p.add(new JLabel("Question text:")); p.add(text);
        p.add(new JLabel("Points:")); p.add(points);
        p.add(new JLabel("Correct option index (0-based):")); p.add(correct);
        p.add(new JLabel("Option 1:")); p.add(opt1);
        p.add(new JLabel("Option 2:")); p.add(opt2);
        p.add(new JLabel("Option 3:")); p.add(opt3);
        p.add(new JLabel("Option 4:")); p.add(opt4);

        int res = JOptionPane.showConfirmDialog(this, p, "Add Question", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION) return;

        try {
            String qid = "q_" + System.currentTimeMillis();
            int pts = Integer.parseInt(points.getText().trim());
            int corr = Integer.parseInt(correct.getText().trim());
            Question q = new Question(qid, text.getText().trim(), corr, pts);
            if (!opt1.getText().trim().isEmpty()) q.addOption(opt1.getText().trim());
            if (!opt2.getText().trim().isEmpty()) q.addOption(opt2.getText().trim());
            if (!opt3.getText().trim().isEmpty()) q.addOption(opt3.getText().trim());
            if (!opt4.getText().trim().isEmpty()) q.addOption(opt4.getText().trim());

            boolean ok = dataService.addQuestionToQuiz(course.getCourseId(), quiz.getQuizId(), q);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Question added.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add question.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openImportDialog() {
        JTextArea area = new JTextArea(10, 60);
        String msg = "Paste questions, one per line, format:\nquestion|opt1;opt2;opt3;opt4|correctIndex|points";
        int res = JOptionPane.showConfirmDialog(this, new JScrollPane(area), msg, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION) return;
        String[] lines = area.getText().split("\n");
        int added = 0;
        for (String line : lines) {
            if (line.trim().isEmpty()) continue; 
            try {
                String[] parts = line.split("|");
                if (parts.length < 4) continue;
                String qt = parts[0].trim();
                String[] opts = parts[1].split(";");
                int corr = Integer.parseInt(parts[2].trim());
                int pts = Integer.parseInt(parts[3].trim());
                String qid = "q_" + System.currentTimeMillis() + "_" + (int)(Math.random()*1000);
                Question q = new Question(qid, qt, corr, pts);
                for (String o : opts) if (!o.trim().isEmpty()) q.addOption(o.trim());
                if (dataService.addQuestionToQuiz(course.getCourseId(), quiz.getQuizId(), q)) added++;
            } catch (Exception ex) {
                // skip invalid line
            }
        }
        JOptionPane.showMessageDialog(this, "Imported " + added + " questions.", "Import Result", JOptionPane.INFORMATION_MESSAGE);
        refreshTable();
    }
}
