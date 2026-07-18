package com.academicpulse.service;

import com.academicpulse.model.CourseResult;
import com.academicpulse.model.Semester;
import com.academicpulse.model.StudentProfile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerformanceService {

    public double calculateCwa(StudentProfile profile) {
        if (profile.getSemesters() == null || profile.getSemesters().isEmpty()) {
            return 0.0;
        }

        double totalWeightedMarks = 0;
        int totalCreditHours = 0;

        for (Semester semester : profile.getSemesters()) {
            for (CourseResult course : semester.getCourseResults()) {
                totalWeightedMarks += course.getWeightedMark();
                totalCreditHours += course.getCreditHours();
            }
        }

        if (totalCreditHours == 0) return 0.0;
        return Math.round((totalWeightedMarks / totalCreditHours) * 100.0) / 100.0;
    }

    public double calculateSwa(Semester semester) {
        if (semester.getCourseResults() == null || semester.getCourseResults().isEmpty()) {
            return 0.0;
        }

        double totalWeightedMarks = 0;
        int totalCreditHours = 0;

        for (CourseResult course : semester.getCourseResults()) {
            totalWeightedMarks += course.getWeightedMark();
            totalCreditHours += course.getCreditHours();
        }

        if (totalCreditHours == 0) return 0.0;
        return Math.round((totalWeightedMarks / totalCreditHours) * 100.0) / 100.0;
    }

    public String determineAcademicStatus(double cwa) {
        if (cwa == 0.0) return "N/A";
        if (cwa >= 70.0) return "First Class (Excellent)";
        if (cwa >= 60.0) return "Second Class Upper (Very Good)";
        if (cwa >= 50.0) return "Second Class Lower (Good)";
        if (cwa >= 40.0) return "Pass";
        return "Fail";
    }

    public void updateCurrentLevel(StudentProfile profile) {
        if (profile.getSemesters() == null || profile.getSemesters().isEmpty()) {
            return;
        }
        
        int maxLevel = 100;
        try {
            maxLevel = Integer.parseInt(profile.getCurrentLevel());
        } catch (NumberFormatException ignored) {}

        for (Semester semester : profile.getSemesters()) {
            try {
                int semLevel = Integer.parseInt(semester.getLevel());
                if (semLevel > maxLevel) {
                    maxLevel = semLevel;
                }
            } catch (NumberFormatException ignored) {}
        }
        
        // Auto-promote if Semester 2 is logged for the maxLevel
        final int finalMaxLevel = maxLevel;
        boolean semester2Logged = profile.getSemesters().stream()
            .anyMatch(s -> "2".equals(s.getSemesterNumber()) && String.valueOf(finalMaxLevel).equals(s.getLevel()));
            
        if (semester2Logged) {
            maxLevel += 100; // Promote to next level (e.g., 100 -> 200)
        }
        
        profile.setCurrentLevel(String.valueOf(maxLevel));
    }
}
