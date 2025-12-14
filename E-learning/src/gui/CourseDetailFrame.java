package gui;
 
import model.*;
import service.DataService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import model.Module;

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

        // Modules (left) and details (right)
        DefaultListModel<String> modModel = new DefaultListModel<>();
        for (Module m : course.getModules()) modModel.addElement(m.getTitle() + " (" + m.getDuration() + " min)");
        JList<String> modList = new JList<>(modModel);
        modList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Details panel: description + video list
        JTextArea detailsText = new JTextArea();
        detailsText.setEditable(false);
        detailsText.setLineWrap(true);
        detailsText.setWrapStyleWord(true);

        DefaultListModel<VideoLecture> videoModel = new DefaultListModel<>();
        JList<VideoLecture> videoList = new JList<>(videoModel);
        videoList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        videoList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> new JLabel(value.getTitle()));

        JButton playVideoBtn = new JButton("Play Selected Video");
        playVideoBtn.addActionListener(ev -> {
            VideoLecture sel = videoList.getSelectedValue();
            if (sel == null) { JOptionPane.showMessageDialog(this, "Select a video to play", "No Video Selected", JOptionPane.WARNING_MESSAGE); return; }
            String url = sel.getVideoUrl();
            if (url == null || url.isEmpty()) { JOptionPane.showMessageDialog(this, "No URL available for this video", "No URL", JOptionPane.ERROR_MESSAGE); return; }
            try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Could not open URL: " + ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.add(new JScrollPane(detailsText), BorderLayout.CENTER);
        JPanel videoBox = new JPanel(new BorderLayout());
        videoBox.add(new JScrollPane(videoList), BorderLayout.CENTER);
        videoBox.add(playVideoBtn, BorderLayout.SOUTH);
        detailsPanel.add(videoBox, BorderLayout.SOUTH);

        JSplitPane modulesSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(modList), detailsPanel);
        modulesSplit.setResizeWeight(0.35);
        center.add(modulesSplit);

        // Show module details when selection changes
        modList.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int idx = modList.getSelectedIndex();
            if (idx >= 0 && idx < course.getModules().size()) {
                Module m = course.getModules().get(idx);
                StringBuilder sb = new StringBuilder();
                sb.append(m.getTitle()).append("\n\n");
                sb.append(m.getDescription()).append("\n\n");

                if (!m.getContents().isEmpty()) {
                    sb.append("Contents:\n");
                    for (Content c : m.getContents()) {
                        sb.append("- ").append(c.getTitle()).append(": ").append(c.getBody()).append("\n");
                    }
                    sb.append("\n");
                }

                if (!m.getResources().isEmpty()) {
                    sb.append("Resources:\n");
                    for (Resource r : m.getResources()) {
                        sb.append("- ").append(r.getTitle()).append(" (" + r.getType() + ")\n");
                    }
                    sb.append("\n");
                }

                detailsText.setText(sb.toString());

                // populate videos list
                videoModel.clear();
                for (VideoLecture v : m.getVideoLectures()) videoModel.addElement(v);
            } else {
                detailsText.setText("");
                videoModel.clear();
            }
        });

        // Right-side quick actions: open separate frames for quizzes and assignments
        JPanel rightActions = new JPanel(new GridLayout(4,1,5,5));
        rightActions.add(new JLabel("Actions", JLabel.CENTER));

        JButton viewQuizzes = new JButton("View Quizzes");
        viewQuizzes.addActionListener(e -> {
            try {
                new QuizListFrame(student, course, dataService).setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        rightActions.add(viewQuizzes);

        JButton viewAssignments = new JButton("View Assignments");
        viewAssignments.addActionListener(e -> {
            try {
                new AssignmentListFrame(student, course, dataService).setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        rightActions.add(viewAssignments);

        JButton refreshBtn = new JButton("Refresh Progress");
        refreshBtn.addActionListener(e -> updateProgress());
        rightActions.add(refreshBtn);

        center.add(rightActions);

        main.add(center, BorderLayout.CENTER);

        add(main);
    }

    public void updateProgress() {
        progressBar.setValue((int) student.getProgress(course.getCourseId()));
    }
}
