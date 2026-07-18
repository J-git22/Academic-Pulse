package com.academicpulse.controller;

import com.academicpulse.model.StudentProfile;
import com.academicpulse.model.User;
import com.academicpulse.repository.StudentProfileRepository;
import com.academicpulse.repository.UserRepository;
import com.academicpulse.service.PerformanceService;
import com.academicpulse.service.ProgramSummaryGenerator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WelcomeController {

    private final UserRepository userRepository;
    private final StudentProfileRepository profileRepository;
    private final ProgramSummaryGenerator programSummaryGenerator;
    private final PerformanceService performanceService;

    public WelcomeController(UserRepository userRepository, StudentProfileRepository profileRepository, ProgramSummaryGenerator programSummaryGenerator, PerformanceService performanceService) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.programSummaryGenerator = programSummaryGenerator;
        this.performanceService = performanceService;
    }

    @GetMapping("/welcome/100")
    public String welcome100(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        if (profile.isOnboardingCompleted() || !"100".equals(profile.getCurrentLevel())) {
            return "redirect:/dashboard";
        }
        
        String summary = programSummaryGenerator.generateSummary(profile.getProgram());
        model.addAttribute("profile", profile);
        model.addAttribute("programSummary", summary);
        
        return "welcome-100";
    }

    @PostMapping("/welcome/100/complete")
    public String completeOnboarding(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        profile.setOnboardingCompleted(true);
        profileRepository.save(profile);
        
        return "redirect:/dashboard";
    }

    @GetMapping("/welcome/400")
    public String welcome400(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        if (profile.isLevel400MessageShown() || !"400".equals(profile.getCurrentLevel())) {
            return "redirect:/dashboard";
        }
        
        double finalCwa = performanceService.calculateCwa(profile);
        
        model.addAttribute("profile", profile);
        model.addAttribute("finalCwa", finalCwa);
        
        return "welcome-400";
    }

    @PostMapping("/welcome/400/complete")
    public String completeLevel400(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        profile.setLevel400MessageShown(true);
        profileRepository.save(profile);
        
        return "redirect:/dashboard";
    }
}
