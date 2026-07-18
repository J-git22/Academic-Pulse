package com.academicpulse.controller;

import com.academicpulse.model.User;
import com.academicpulse.model.StudentProfile;
import com.academicpulse.repository.UserRepository;
import com.academicpulse.repository.StudentProfileRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, StudentProfileRepository studentProfileRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.studentProfileRepository = studentProfileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("profile", new StudentProfile());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(User user, StudentProfile profile) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "redirect:/register?error";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_STUDENT");
        
        User savedUser = userRepository.save(user);
        profile.setUser(savedUser);
        studentProfileRepository.save(profile);
        
        return "redirect:/login?registered";
    }
}
