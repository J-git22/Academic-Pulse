package ui;

import model.Student;
import service.StudentService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private Student student;
    private StudentService studentService;

    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    public MainFrame() {
        studentService = new StudentService();
        student = studentService.createOrLoadStudent("KNUST Student", "Computer Science", "ID123", 40.0);
        
        setTitle("AcademicPulse - KNUST Personal Academic Intelligence System");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initUI();
        
        // Save on close
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                studentService.save(student);
            }
        });
    }

    private void initUI() {
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        DashboardPanel dashboardPanel = new DashboardPanel(this, student);
        AddSemesterPanel addSemesterPanel = new AddSemesterPanel(this, student, studentService);
        StrategyPanel strategyPanel = new StrategyPanel(this, student, studentService);
        ReportPanel reportPanel = new ReportPanel(this, student);

        mainContentPanel.add(dashboardPanel, "Dashboard");
        mainContentPanel.add(addSemesterPanel, "AddSemester");
        mainContentPanel.add(strategyPanel, "Strategy");
        mainContentPanel.add(reportPanel, "Report");

        JPanel sidebar = new JPanel(new GridLayout(6, 1, 10, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnAddSemester = new JButton("Add Semester Results");
        JButton btnReport = new JButton("Performance Report");
        JButton btnStrategy = new JButton("Upcoming Semester Strategy");
        JButton btnExit = new JButton("Exit");

        btnDashboard.addActionListener(e -> { dashboardPanel.refresh(); showPanel("Dashboard"); });
        btnAddSemester.addActionListener(e -> showPanel("AddSemester"));
        btnReport.addActionListener(e -> { reportPanel.refresh(); showPanel("Report"); });
        btnStrategy.addActionListener(e -> showPanel("Strategy"));
        btnExit.addActionListener(e -> { studentService.save(student); System.exit(0); });

        sidebar.add(btnDashboard);
        sidebar.add(btnAddSemester);
        sidebar.add(btnReport);
        sidebar.add(btnStrategy);
        sidebar.add(btnExit);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sidebar, mainContentPanel);
        splitPane.setDividerLocation(200);
        add(splitPane);
    }

    public void showPanel(String name) {
        cardLayout.show(mainContentPanel, name);
    }
}
