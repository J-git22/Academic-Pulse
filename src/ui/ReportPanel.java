package ui;

import model.Student;
import model.AcademicLevel;
import model.Semester;
import service.ReportService;

import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {
    private Student student;
    private JTextArea txtReport;
    private JComboBox<String> cbSemesters;

    public ReportPanel(MainFrame parent, Student student) {
        this.student = student;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Select Semester:"));
        cbSemesters = new JComboBox<>();
        top.add(cbSemesters);

        JButton btnGenerate = new JButton("Generate Report");
        top.add(btnGenerate);

        add(top, BorderLayout.NORTH);

        txtReport = new JTextArea();
        txtReport.setEditable(false);
        add(new JScrollPane(txtReport), BorderLayout.CENTER);

        btnGenerate.addActionListener(e -> {
            String selected = (String) cbSemesters.getSelectedItem();
            if (selected == null) return;
            for (AcademicLevel l : student.getLevels()) {
                for (Semester s : l.getSemesters()) {
                    if ((l.getName() + " - " + s.getName()).equals(selected)) {
                        txtReport.setText(new ReportService().generateSemesterReport(student, s));
                        return;
                    }
                }
            }
        });
    }

    public void refresh() {
        cbSemesters.removeAllItems();
        for (AcademicLevel l : student.getLevels()) {
            for (Semester s : l.getSemesters()) {
                cbSemesters.addItem(l.getName() + " - " + s.getName());
            }
        }
    }
}
