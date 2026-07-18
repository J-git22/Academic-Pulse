package com.academicpulse.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AcademicLevel implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name; // e.g., "Level 100"
    private List<Semester> semesters;
    private boolean completed;

    public AcademicLevel(String name) {
        this.name = name;
        this.semesters = new ArrayList<>();
        this.completed = false;
    }

    public String getName() { return name; }
    public List<Semester> getSemesters() { return semesters; }
    
    public void addSemester(Semester semester) {
        this.semesters.add(semester);
    }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
