package gui;

import model.*;
import service.DataService;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class QuizFrame extends JFrame {
    private Student student;
    private Course course;
    private Quiz quiz;
    private DataService dataService;

    private List<ButtonGroup> groups = new ArrayList<>();

    public QuizFrame(Student student, Course course, Quiz quiz, DataService dataService) {
        this.student = student;
        this.course = course;
        this.quiz = quiz;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Quiz: " + quiz.getTitle());
        setSize(600, 600);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        JPanel qPanel = new JPanel();
        qPanel.setLayout(new BoxLayout(qPanel, BoxLayout.Y_AXIS));

        for (Question q : quiz.getQuestions()) {
            JPanel single = new JPanel(new BorderLayout());
            single.setBorder(BorderFactory.createTitledBorder(q.getQuestionText()));
            ButtonGroup bg = new ButtonGroup();
            JPanel opts = new JPanel(new GridLayout(q.getOptions().size(), 1));
            for (int i = 0; i < q.getOptions().size(); i++) {
                JRadioButton rb = new JRadioButton(q.getOptions().get(i));
                rb.setActionCommand(String.valueOf(i));
                bg.add(rb);
                opts.add(rb);
            }
            groups.add(bg);
            single.add(opts, BorderLayout.CENTER);
            qPanel.add(single);
        }

        JButton submit = new JButton("Submit Quiz");
        submit.addActionListener(e -> submitQuiz());

        main.add(new JScrollPane(qPanel), BorderLayout.CENTER);
        main.add(submit, BorderLayout.SOUTH);
        add(main);
    }

    private void submitQuiz() {
        try {
            int totalPoints = quiz.getTotalPoints();
            int earned = 0;
            List<Question> questions = quiz.getQuestions();
            for (int i = 0; i < groups.size(); i++) {
                ButtonGroup bg = groups.get(i);
                String sel = null;
                if (bg.getSelection() != null) sel = bg.getSelection().getActionCommand();
                int selected = sel == null ? -1 : Integer.parseInt(sel);
                Question q = questions.get(i);
                if (selected == q.getCorrectOptionIndex()) earned += q.getPoints();
            }

            double percent = totalPoints == 0 ? 0 : (earned * 100.0 / totalPoints);
            dataService.submitQuizScore(student, course.getCourseId(), quiz.getQuizId(), percent);
            JOptionPane.showMessageDialog(this, "You scored " + String.format("%.1f", percent) + "%", "Quiz Result", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
