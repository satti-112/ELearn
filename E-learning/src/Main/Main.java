package Main;

import gui.LoginFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.EventQueue;

public class Main {
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Push an EventQueue that catches uncaught exceptions on the EDT and reports them
        EventQueue systemQueue = Toolkit.getDefaultToolkit().getSystemEventQueue();
        systemQueue.push(new EventQueue() {
            @Override
            protected void dispatchEvent(AWTEvent event) {
                try {
                    super.dispatchEvent(event);
                } catch (Throwable t) {
                    t.printStackTrace();
                    // Show a simple dialog on the EDT to surface the real exception
                    SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null, t.toString(), "Unhandled Error", JOptionPane.ERROR_MESSAGE));
                }
            }
        });

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}