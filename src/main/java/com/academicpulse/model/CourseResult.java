package com.academicpulse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "course_results")
public class CourseResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "semester_id")
    private Semester semester;

    private String courseCode;
    private String courseName;
    private int creditHours;
    private double mark;
    
    private String grade;
    private String remark;
    private boolean passed;
    private double weightedMark;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Semester getSemester() { return semester; }
    public void setSemester(Semester semester) { this.semester = semester; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public int getCreditHours() { return creditHours; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }
    public double getMark() { return mark; }
    public void setMark(double mark) { this.mark = mark; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public boolean isPassed() { return passed; }
    public void setPassed(boolean passed) { this.passed = passed; }
    public double getWeightedMark() { return weightedMark; }
    public void setWeightedMark(double weightedMark) { this.weightedMark = weightedMark; }
}
