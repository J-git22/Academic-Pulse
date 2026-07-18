package com.academicpulse.controller;

import com.academicpulse.model.StudentProfile;
import com.academicpulse.model.User;
import com.academicpulse.repository.StudentProfileRepository;
import com.academicpulse.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GoalsController {

    private final UserRepository userRepository;
    private final StudentProfileRepository profileRepository;

    public GoalsController(UserRepository userRepository, StudentProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @GetMapping("/goals")
    public String goals(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        model.addAttribute("profile", profile);
        
        return "goals";
    }
}
