package com.academicpulse.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class UpcomingCourseService {

    public Map<String, String> generateAdviceForCourses(java.util.List<String> courseNames) {
        Map<String, String> adviceMap = new HashMap<>();
        
        for (String course : courseNames) {
            if (course == null || course.trim().isEmpty()) continue;
            
            String lower = course.toLowerCase();
            String advice = "";
            
            if (lower.contains("math") || lower.contains("calculus") || lower.contains("algebra")) {
                advice = "Requires intense daily practice. Focus on understanding the core theorems rather than memorizing formulas. Do not fall behind.";
            } else if (lower.contains("program") || lower.contains("software") || lower.contains("code") || lower.contains("data") || lower.contains("algorithm")) {
                advice = "Highly practical. You must write code to pass. Setup your development environment early and start projects on day one. Extremely high priority.";
            } else if (lower.contains("physics") || lower.contains("mechanics") || lower.contains("electronics")) {
                advice = "Conceptually dense. Combines heavy mathematics with abstract theories. Attend all lab sessions as they clarify the lectures.";
            } else if (lower.contains("english") || lower.contains("writing") || lower.contains("communication")) {
                advice = "Reading heavy. Don't leave assignments to the last minute. Build strong essay structures and participate in class discussions.";
            } else if (lower.contains("business") || lower.contains("management") || lower.contains("accounting") || lower.contains("econ")) {
                advice = "Focus on case studies and real-world application. Grasp the fundamental principles early, as later topics compound rapidly.";
            } else {
                advice = "This course requires consistent attention. Review your notes weekly, engage with the lecturer, and form a strong study group.";
            }
            
            adviceMap.put(course, advice);
        }
        
        return adviceMap;
    }
}
