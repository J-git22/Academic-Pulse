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
public class DashboardController {

    private final UserRepository userRepository;
    private final StudentProfileRepository profileRepository;
    private final PerformanceService performanceService;

    public DashboardController(UserRepository userRepository, StudentProfileRepository profileRepository, PerformanceService performanceService) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.performanceService = performanceService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        // Auto-update level
        performanceService.updateCurrentLevel(profile);
        profileRepository.save(profile);
        
        // Intercept for Onboarding (Level 100)
        if ("100".equals(profile.getCurrentLevel()) && !profile.isOnboardingCompleted()) {
            return "redirect:/welcome/100";
        }
        
        // Intercept for Graduation Message (Level 400)
        if ("400".equals(profile.getCurrentLevel()) && !profile.isLevel400MessageShown()) {
            return "redirect:/welcome/400";
        }
        
        double currentCwa = performanceService.calculateCwa(profile);
        String status = performanceService.determineAcademicStatus(currentCwa);
        
        model.addAttribute("profile", profile);
        model.addAttribute("currentCwa", currentCwa);
        model.addAttribute("status", status);
        model.addAttribute("cwaChange", "+0.00"); // To be implemented with historical data
        model.addAttribute("performanceService", performanceService);
        
        return "dashboard";
    }
}
