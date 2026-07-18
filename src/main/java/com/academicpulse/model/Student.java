package com.academicpulse.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String program;
    private String studentId;
    private double passMark;
    private List<AcademicLevel> levels;
    private AcademicGoal currentGoal;

    public Student(String name, String program, String studentId, double passMark) {
        this.name = name;
        this.program = program;
        this.studentId = studentId;
        this.passMark = passMark;
        this.levels = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getProgram() { return program; }
    public String getStudentId() { return studentId; }
    public double getPassMark() { return passMark; }
    
    public void setPassMark(double passMark) { this.passMark = passMark; }

    public List<AcademicLevel> getLevels() { return levels; }

    public void addLevel(AcademicLevel level) {
        this.levels.add(level);
    }

    public AcademicGoal getCurrentGoal() { return currentGoal; }
    public void setCurrentGoal(AcademicGoal currentGoal) { this.currentGoal = currentGoal; }
}
