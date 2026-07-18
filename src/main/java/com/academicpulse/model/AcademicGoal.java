package com.academicpulse.model;

import java.io.Serializable;

public class AcademicGoal implements Serializable {
    private static final long serialVersionUID = 1L;
    private double targetCwa;
    private double targetSemesterAverage;
    private int maximumFailedCourses;

    public AcademicGoal(double targetCwa, double targetSemesterAverage, int maximumFailedCourses) {
        this.targetCwa = targetCwa;
        this.targetSemesterAverage = targetSemesterAverage;
        this.maximumFailedCourses = maximumFailedCourses;
    }

    public double getTargetCwa() { return targetCwa; }
    public double getTargetSemesterAverage() { return targetSemesterAverage; }
    public int getMaximumFailedCourses() { return maximumFailedCourses; }
}
