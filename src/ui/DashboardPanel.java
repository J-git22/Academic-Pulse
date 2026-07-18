package ui;

import model.Student;
import analytics.CWAAnalytics;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private Student student;
    private JLabel lblCwa;

    public DashboardPanel(MainFrame parent, Student student) {
        this.student = student;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Welcome to AcademicPulse");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.add(new JLabel("Name: " + student.getName()));
        infoPanel.add(new JLabel("Program: " + student.getProgram()));
        
        lblCwa = new JLabel("Current CWA: " + String.format("%.2f", CWAAnalytics.calculateCWA(student)));
        lblCwa.setFont(new Font("Arial", Font.BOLD, 18));
        infoPanel.add(lblCwa);
        
        add(infoPanel, BorderLayout.CENTER);
    }

    public void refresh() {
        lblCwa.setText("Current CWA: " + String.format("%.2f", CWAAnalytics.calculateCWA(student)));
    }
}
