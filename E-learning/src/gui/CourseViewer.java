package gui;

import model.*;
import  model.Module;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeSelectionModel;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class CourseViewer extends JFrame {

    private Course currentCourse;

    // UI Components
    private JTree navigationTree;
    private JLabel contentTitle;
    private JTextArea contentBody;
    private JButton actionButton;

    public CourseViewer(Course course) {
        this.currentCourse = course;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Learning: " + currentCourse.getTitle());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only closes this window, not the whole app
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Top Bar (Back button logic could go here)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.LIGHT_GRAY);
        topPanel.add(new JLabel("Currently viewing: " + currentCourse.getTitle()));
        add(topPanel, BorderLayout.NORTH);

        // 2. Create Split Pane
        JSplitPane splitPane = new JSplitPane();
        splitPane.setDividerLocation(300);
        splitPane.setDividerSize(5);

        // 3. Left Side: Navigation Tree
        splitPane.setLeftComponent(createTreePanel());

        // 4. Right Side: Content Area
        splitPane.setRightComponent(createContentPanel());

        add(splitPane, BorderLayout.CENTER);
    }

    private JScrollPane createTreePanel() {
        // Root Node is the Course itself
        DefaultMutableTreeNode root = new DefaultMutableTreeNode(currentCourse);

        // Build hierarchy: Modules -> Contents/Videos
        for (Module module : currentCourse.getModules()) {
            DefaultMutableTreeNode moduleNode = new DefaultMutableTreeNode(module);

            // Add Text Content Nodes
            for (Content content : module.getContents()) {
                moduleNode.add(new DefaultMutableTreeNode(content));
            }

            // Add Video Nodes
            for (VideoLecture video : module.getVideoLectures()) {
                moduleNode.add(new DefaultMutableTreeNode(video));
            }

            root.add(moduleNode);
        }

        DefaultTreeModel treeModel = new DefaultTreeModel(root);
        navigationTree = new JTree(treeModel);
        navigationTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);

        // Listener for clicks
        navigationTree.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) navigationTree.getLastSelectedPathComponent();
            if (node == null) return;
            displayContent(node.getUserObject());
        });

        return new JScrollPane(navigationTree);
    }

    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Content Title
        contentTitle = new JLabel("Welcome to " + currentCourse.getTitle());
        contentTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        contentTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Content Body
        contentBody = new JTextArea();
        contentBody.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        contentBody.setLineWrap(true);
        contentBody.setWrapStyleWord(true);
        contentBody.setEditable(false);
        contentBody.setText(currentCourse.getDescription());

        // Footer (Action Button)
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT));
        footer.setBackground(Color.WHITE);
        actionButton = new JButton("Watch Video");
        actionButton.setVisible(false);
        footer.add(actionButton);

        panel.add(contentTitle, BorderLayout.NORTH);
        panel.add(new JScrollPane(contentBody), BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    private void displayContent(Object userObject) {
        // Reset UI state
        actionButton.setVisible(false);
        // Remove old listeners to prevent stacking
        for(var l : actionButton.getActionListeners()) actionButton.removeActionListener(l);

        if (userObject instanceof Course) {
            Course c = (Course) userObject;
            contentTitle.setText(c.getTitle());
            contentBody.setText(c.getDescription());
        }
        else if (userObject instanceof Module) {
            Module m = (Module) userObject;
            contentTitle.setText("Module: " + m.getTitle());
            contentBody.setText(m.getDescription() + "\n\nSelect a topic inside this module to view details.");
        }
        else if (userObject instanceof Content) {
            Content c = (Content) userObject;
            // Using the methods we added to Content.java
            contentTitle.setText(c.getTitle());
            contentBody.setText(c.getBody());
        }
        else if (userObject instanceof VideoLecture) {
            VideoLecture v = (VideoLecture) userObject;
            contentTitle.setText("Video: " + v.getTitle());
            contentBody.setText(v.getDescription() + "\n\nDuration: " + v.getDuration() + " minutes.");

            actionButton.setText("Open on YouTube");
            actionButton.setVisible(true);
            actionButton.addActionListener(e -> openWebpage(v.getUrl()));
        }
    }

    private void openWebpage(String urlString) {
        try {
            Desktop.getDesktop().browse(new URI(urlString));
        } catch (IOException | URISyntaxException e) {
            JOptionPane.showMessageDialog(this, "Error opening link: " + e.getMessage());
        }
    }
}