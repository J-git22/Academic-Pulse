package ui;

import model.Student;
import model.AcademicLevel;
import model.Semester;
import model.CourseResult;
import service.StudentService;
import service.SemesterService;

import javax.swing.*;
import java.awt.*;

public class AddSemesterPanel extends JPanel {
    private Student student;
    private StudentService service;

    public AddSemesterPanel(MainFrame parent, Student student, StudentService service) {
        this.student = student;
        this.service = service;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(new JLabel("Add Semester Results"), BorderLayout.NORTH);
        
        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.add(new JLabel("Level (e.g. Level 100):"));
        JTextField txtLevel = new JTextField();
        form.add(txtLevel);

        form.add(new JLabel("Semester (e.g. Semester 1):"));
        JTextField txtSem = new JTextField();
        form.add(txtSem);

        form.add(new JLabel("Course Code:"));
        JTextField txtCode = new JTextField();
        form.add(txtCode);

        form.add(new JLabel("Course Name:"));
        JTextField txtName = new JTextField();
        form.add(txtName);

        form.add(new JLabel("Credit Hours:"));
        JTextField txtCredits = new JTextField();
        form.add(txtCredits);

        form.add(new JLabel("Mark:"));
        JTextField txtMark = new JTextField();
        form.add(txtMark);

        JButton btnAdd = new JButton("Add Result");
        btnAdd.addActionListener(e -> {
            try {
                String levelName = txtLevel.getText();
                String semName = txtSem.getText();
                String code = txtCode.getText();
                String name = txtName.getText();
                int credits = Integer.parseInt(txtCredits.getText());
                double mark = Double.parseDouble(txtMark.getText());

                AcademicLevel level = null;
                for (AcademicLevel l : student.getLevels()) {
                    if (l.getName().equals(levelName)) { level = l; break; }
                }
                if (level == null) {
                    level = new AcademicLevel(levelName);
                    student.addLevel(level);
                }

                Semester semester = null;
                for (Semester s : level.getSemesters()) {
                    if (s.getName().equals(semName)) { semester = s; break; }
                }
                if (semester == null) {
                    semester = new Semester(semName);
                    level.addSemester(semester);
                }

                CourseResult cr = new CourseResult(code, name, credits, mark);
                new SemesterService().addCourseResultToSemester(semester, cr, student.getPassMark());
                
                service.save(student);
                JOptionPane.showMessageDialog(this, "Course Added!");
                
                txtCode.setText("");
                txtName.setText("");
                txtCredits.setText("");
                txtMark.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        add(form, BorderLayout.CENTER);
        add(btnAdd, BorderLayout.SOUTH);
    }
}
