package com.academicpulse.service;

import com.academicpulse.model.CourseResult;
import com.academicpulse.model.Semester;
import com.academicpulse.model.StudentProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StrategyService {

    public String generateStrategyPlan(StudentProfile profile, double currentCwa) {
        if (profile.getSemesters() == null || profile.getSemesters().isEmpty()) {
            return "Log your first semester to receive a personalized academic strategy plan.";
        }

        StringBuilder strategy = new StringBuilder();

        // 1. Current Standing Analysis
        strategy.append("<h4>1. Academic Standing Analysis</h4>");
        if (currentCwa >= 70.0) {
            strategy.append("<p>Outstanding performance! You are currently on track for a First Class degree. The strategy here is consistency. Focus on maintaining high marks in high-credit courses.</p>");
        } else if (currentCwa >= 60.0) {
            strategy.append("<p>Strong performance! You are currently in the Second Class Upper bracket. To push towards First Class, you need to average above 75 in your upcoming high-credit core courses.</p>");
        } else if (currentCwa >= 50.0) {
            strategy.append("<p>Good standing. You are in the Second Class Lower bracket. Focus on identifying and improving your weak subjects. Consider forming study groups for courses you find difficult.</p>");
        } else {
            strategy.append("<p>You are currently below the Second Class Lower threshold. It is highly recommended to reassess your study habits, attend all tutorials, and consult your academic tutor for guidance.</p>");
        }

        // 2. Strengths and Weaknesses
        strategy.append("<h4 class='mt-4'>2. Subject Area Analysis</h4>");
        List<CourseResult> allCourses = new ArrayList<>();
        for (Semester s : profile.getSemesters()) {
            allCourses.addAll(s.getCourseResults());
        }

        if (!allCourses.isEmpty()) {
            CourseResult best = allCourses.get(0);
            CourseResult worst = allCourses.get(0);

            for (CourseResult cr : allCourses) {
                if (cr.getMark() > best.getMark()) best = cr;
                if (cr.getMark() < worst.getMark()) worst = cr;
            }

            strategy.append("<p><strong>Strongest Subject:</strong> ").append(best.getCourseName()).append(" (").append(best.getGrade()).append(")</p>");
            strategy.append("<p><strong>Area for Improvement:</strong> ").append(worst.getCourseName()).append(" (").append(worst.getGrade()).append("). Review your preparation methods for this type of course.</p>");
        }

        // 3. Actionable Advice
        strategy.append("<h4 class='mt-4'>3. Recommended Action Plan</h4>");
        strategy.append("<ul>");
        strategy.append("<li>Prioritize studying for 3-credit and 4-credit courses as they heavily impact your CWA.</li>");
        strategy.append("<li>Start exam preparation at least 4 weeks in advance to avoid cramming.</li>");
        strategy.append("<li>Utilize KNUST past questions to understand examiner expectations.</li>");
        strategy.append("</ul>");

        return strategy.toString();
    }
}
