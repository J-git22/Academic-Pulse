package com.academicpulse.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "semesters")
public class Semester {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_profile_id")
    private StudentProfile studentProfile;

    private String academicYear;
    private String level;
    private String semesterNumber;

    @OneToMany(mappedBy = "semester", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseResult> courseResults = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public StudentProfile getStudentProfile() { return studentProfile; }
    public void setStudentProfile(StudentProfile studentProfile) { this.studentProfile = studentProfile; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getSemesterNumber() { return semesterNumber; }
    public void setSemesterNumber(String semesterNumber) { this.semesterNumber = semesterNumber; }
    public List<CourseResult> getCourseResults() { return courseResults; }
    public void setCourseResults(List<CourseResult> courseResults) { this.courseResults = courseResults; }
}
