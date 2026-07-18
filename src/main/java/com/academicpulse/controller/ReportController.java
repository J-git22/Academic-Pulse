package com.academicpulse.controller;

import com.academicpulse.model.StudentProfile;
import com.academicpulse.model.User;
import com.academicpulse.repository.StudentProfileRepository;
import com.academicpulse.repository.UserRepository;
import com.academicpulse.service.PerformanceService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    private final UserRepository userRepository;
    private final StudentProfileRepository profileRepository;
    private final PerformanceService performanceService;

    public ReportController(UserRepository userRepository, StudentProfileRepository profileRepository, PerformanceService performanceService) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.performanceService = performanceService;
    }

    @GetMapping("/reports")
    public String reports(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        double currentCwa = performanceService.calculateCwa(profile);
        String status = performanceService.determineAcademicStatus(currentCwa);
        
        model.addAttribute("profile", profile);
        model.addAttribute("currentCwa", currentCwa);
        model.addAttribute("status", status);
        model.addAttribute("performanceService", performanceService);
        
        return "reports";
    }
}
