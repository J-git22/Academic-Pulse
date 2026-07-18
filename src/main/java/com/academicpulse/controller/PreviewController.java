package com.academicpulse.controller;

import com.academicpulse.service.UpcomingCourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class PreviewController {

    private final UpcomingCourseService upcomingCourseService;

    public PreviewController(UpcomingCourseService upcomingCourseService) {
        this.upcomingCourseService = upcomingCourseService;
    }

    @GetMapping("/preview")
    public String previewPage() {
        return "course-preview";
    }

    @PostMapping("/preview/analyze")
    public String analyzePreview(@RequestParam("courseName") List<String> courseNames, Model model) {
        Map<String, String> advice = upcomingCourseService.generateAdviceForCourses(courseNames);
        model.addAttribute("adviceMap", advice);
        return "course-preview";
    }
}
