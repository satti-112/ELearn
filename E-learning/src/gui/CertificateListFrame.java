package gui;

import model.Certificate;
import model.Student;
import service.DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class CertificateListFrame extends JFrame {
    private Student student;
    private DataService dataService;
    private JTable certTable;

    public CertificateListFrame(Student student, DataService dataService) {
        this.student = student;
        this.dataService = dataService;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("My Certificates");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        String[] cols = {"ID", "Course", "Issued", "Score"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        certTable = new JTable(model);
        certTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(certTable), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton viewBtn = new JButton("View");
        viewBtn.addActionListener(e -> viewSelectedCertificate());
        bottom.add(viewBtn);
        add(bottom, BorderLayout.SOUTH);

        loadCertificates();
    }

    private void loadCertificates() {
        DefaultTableModel model = (DefaultTableModel) certTable.getModel();
        model.setRowCount(0);
        List<Certificate> certs = dataService.getStudentCertificates(student);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        for (Certificate c : certs) {
            model.addRow(new Object[]{c.getCertificateId(), c.getCourse().getTitle(), fmt.format(c.getIssueDate()), String.format("%.2f", c.getFinalScore())});
        }
        if (certs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "You have no certificates yet.", "No Certificates", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void viewSelectedCertificate() {
        int i = certTable.getSelectedRow();
        if (i == -1) {
            JOptionPane.showMessageDialog(this, "Select a certificate to view.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String certId = (String) certTable.getValueAt(i, 0);
        for (Certificate c : dataService.getStudentCertificates(student)) {
            if (c.getCertificateId().equals(certId)) {
                String msg = "Certificate ID: " + c.getCertificateId() + "\nCourse: " + c.getCourse().getTitle() + "\nStudent: " + c.getStudent().getFirstName() + " " + c.getStudent().getLastName() + "\nScore: " + c.getFinalScore() + "\nIssued: " + c.getIssueDate();
                JOptionPane.showMessageDialog(this, msg, "Certificate Details", JOptionPane.INFORMATION_MESSAGE);
                break;
            }
        }
    }
}
