package com.academicpulse.controller;

import com.academicpulse.model.StudentProfile;
import com.academicpulse.model.User;
import com.academicpulse.repository.StudentProfileRepository;
import com.academicpulse.repository.UserRepository;
import com.academicpulse.service.PerformanceService;
import com.academicpulse.service.StrategyService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StrategyController {

    private final UserRepository userRepository;
    private final StudentProfileRepository profileRepository;
    private final PerformanceService performanceService;
    private final StrategyService strategyService;

    public StrategyController(UserRepository userRepository, StudentProfileRepository profileRepository, PerformanceService performanceService, StrategyService strategyService) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.performanceService = performanceService;
        this.strategyService = strategyService;
    }

    @GetMapping("/strategy")
    public String strategy(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        double currentCwa = performanceService.calculateCwa(profile);
        String strategyPlan = strategyService.generateStrategyPlan(profile, currentCwa);
        
        model.addAttribute("profile", profile);
        model.addAttribute("strategyPlan", strategyPlan);
        
        return "strategy";
    }
}
