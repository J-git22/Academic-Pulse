package ui;

import model.Student;
import model.AcademicLevel;
import model.Semester;
import model.UpcomingCourse;
import service.StudentService;
import service.StrategyService;

import javax.swing.*;
import java.awt.*;

public class StrategyPanel extends JPanel {
    private Student student;
    private StudentService service;

    public StrategyPanel(MainFrame parent, Student student, StudentService service) {
        this.student = student;
        this.service = service;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
        form.add(new JLabel("Level (e.g. Level 200):"));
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

        form.add(new JLabel("Course Type:"));
        JComboBox<String> cbType = new JComboBox<>(new String[]{"Theory", "Programming", "Mathematics", "Practical"});
        form.add(cbType);

        JButton btnAdd = new JButton("Add Upcoming Course");
        form.add(btnAdd);

        JButton btnGenerate = new JButton("Generate Strategy");
        form.add(btnGenerate);

        add(form, BorderLayout.NORTH);

        JTextArea txtStrategy = new JTextArea();
        txtStrategy.setEditable(false);
        add(new JScrollPane(txtStrategy), BorderLayout.CENTER);

        btnAdd.addActionListener(e -> {
            try {
                String levelName = txtLevel.getText();
                String semName = txtSem.getText();
                String code = txtCode.getText();
                String name = txtName.getText();
                int credits = Integer.parseInt(txtCredits.getText());
                String type = (String) cbType.getSelectedItem();

                boolean isProg = type.equals("Programming");
                boolean isMath = type.equals("Mathematics");
                boolean isPrac = type.equals("Practical");
                boolean isTheo = type.equals("Theory");

                UpcomingCourse uc = new UpcomingCourse(code, name, credits, isPrac, isTheo, isMath, isProg, false);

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

                semester.addUpcomingCourse(uc);
                service.save(student);
                JOptionPane.showMessageDialog(this, "Upcoming Course Added!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        btnGenerate.addActionListener(e -> {
            String levelName = txtLevel.getText();
            String semName = txtSem.getText();
            for (AcademicLevel l : student.getLevels()) {
                if (l.getName().equals(levelName)) {
                    for (Semester s : l.getSemesters()) {
                        if (s.getName().equals(semName)) {
                            txtStrategy.setText(new StrategyService().generateUpcomingSemesterStrategyReport(student, s));
                            return;
                        }
                    }
                }
            }
            txtStrategy.setText("No courses found for this semester.");
        });
    }
}
