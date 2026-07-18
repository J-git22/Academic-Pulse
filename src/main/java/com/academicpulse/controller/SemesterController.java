package com.academicpulse.controller;

import com.academicpulse.model.StudentProfile;
import com.academicpulse.model.User;
import com.academicpulse.model.Semester;
import com.academicpulse.repository.SemesterRepository;
import com.academicpulse.repository.StudentProfileRepository;
import com.academicpulse.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.academicpulse.model.CourseResult;
import com.academicpulse.repository.CourseResultRepository;

@Controller
public class SemesterController {

    private final UserRepository userRepository;
    private final StudentProfileRepository profileRepository;
    private final SemesterRepository semesterRepository;
    private final CourseResultRepository courseResultRepository;

    public SemesterController(UserRepository userRepository, StudentProfileRepository profileRepository, SemesterRepository semesterRepository, CourseResultRepository courseResultRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.semesterRepository = semesterRepository;
        this.courseResultRepository = courseResultRepository;
    }

    @GetMapping("/semesters")
    public String semesters(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        model.addAttribute("profile", profile);
        model.addAttribute("newSemester", new Semester());
        
        return "semesters";
    }

    @PostMapping("/semesters/add")
    public String addSemester(Authentication authentication, Semester semester) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        semester.setStudentProfile(profile);
        semester.setLevel(profile.getCurrentLevel());
        semesterRepository.save(semester);
        
        return "redirect:/semesters";
    }

    @GetMapping("/semesters/{id}")
    public String viewSemester(@PathVariable Long id, Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        Semester semester = semesterRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid semester Id:" + id));
        
        // Ensure the student owns this semester
        if (!semester.getStudentProfile().getId().equals(profile.getId())) {
            return "redirect:/semesters";
        }
        
        model.addAttribute("profile", profile);
        model.addAttribute("semester", semester);
        model.addAttribute("newCourse", new CourseResult());
        
        return "course-entry";
    }

    @PostMapping("/semesters/{id}/courses/add")
    public String addCourseBulk(@PathVariable Long id, Authentication authentication, 
                                @org.springframework.web.bind.annotation.RequestParam(value="code", required=false) java.util.List<String> codes,
                                @org.springframework.web.bind.annotation.RequestParam(value="name", required=false) java.util.List<String> names,
                                @org.springframework.web.bind.annotation.RequestParam(value="creditHours", required=false) java.util.List<Integer> creditHours,
                                @org.springframework.web.bind.annotation.RequestParam(value="mark", required=false) java.util.List<Double> marks) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        Semester semester = semesterRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid semester Id:" + id));
        
        if (!semester.getStudentProfile().getId().equals(profile.getId())) {
            return "redirect:/semesters";
        }
        
        if (codes != null) {
            for (int i = 0; i < codes.size(); i++) {
                if (codes.get(i) == null || codes.get(i).trim().isEmpty()) continue;
                
                CourseResult courseResult = new CourseResult();
                courseResult.setCourseCode(codes.get(i));
                courseResult.setCourseName(names != null && names.size() > i ? names.get(i) : "");
                courseResult.setCreditHours(creditHours != null && creditHours.size() > i ? creditHours.get(i) : 3);
                
                double mark = (marks != null && marks.size() > i && marks.get(i) != null) ? marks.get(i) : 0.0;
                courseResult.setMark(mark);
                courseResult.setWeightedMark(mark * courseResult.getCreditHours());
                
                if (mark >= 70) {
                    courseResult.setGrade("A"); courseResult.setRemark("Excellent"); courseResult.setPassed(true);
                } else if (mark >= 60) {
                    courseResult.setGrade("B"); courseResult.setRemark("Very Good"); courseResult.setPassed(true);
                } else if (mark >= 50) {
                    courseResult.setGrade("C"); courseResult.setRemark("Good"); courseResult.setPassed(true);
                } else if (mark >= 40) {
                    courseResult.setGrade("D"); courseResult.setRemark("Pass"); courseResult.setPassed(true);
                } else {
                    courseResult.setGrade("F"); courseResult.setRemark("Fail"); courseResult.setPassed(false);
                }
                
                courseResult.setSemester(semester);
                courseResultRepository.save(courseResult);
            }
        }
        
        return "redirect:/semesters/" + id;
    }

    @PostMapping("/semesters/{id}/courses/import")
    public String importResultSlip(@PathVariable Long id, Authentication authentication, 
                                   @org.springframework.web.bind.annotation.RequestParam("resultSlip") org.springframework.web.multipart.MultipartFile file) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        StudentProfile profile = profileRepository.findByUser(user);
        
        Semester semester = semesterRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid semester Id:" + id));
        
        if (!semester.getStudentProfile().getId().equals(profile.getId())) {
            return "redirect:/semesters";
        }
        
        // MOCK OCR LOGIC:
        // In a real application, we would send `file.getBytes()` to Google Cloud Vision or Tesseract OCR.
        // For this prototype, we simulate extraction by adding 4 generic high-performance courses.
        
        String[] mockCodes = {"CS301", "CS303", "MATH301", "ENG305"};
        String[] mockNames = {"Advanced Algorithms", "Software Engineering", "Differential Equations", "Technical Writing"};
        int[] mockCredits = {3, 3, 3, 2};
        double[] mockMarks = {85.5, 78.0, 92.0, 88.0};
        
        for (int i = 0; i < mockCodes.length; i++) {
            CourseResult cr = new CourseResult();
            cr.setCourseCode(mockCodes[i]);
            cr.setCourseName(mockNames[i]);
            cr.setCreditHours(mockCredits[i]);
            cr.setMark(mockMarks[i]);
            cr.setWeightedMark(mockMarks[i] * mockCredits[i]);
            
            if (mockMarks[i] >= 70) { cr.setGrade("A"); cr.setRemark("Excellent"); cr.setPassed(true); }
            else if (mockMarks[i] >= 60) { cr.setGrade("B"); cr.setRemark("Very Good"); cr.setPassed(true); }
            
            cr.setSemester(semester);
            courseResultRepository.save(cr);
        }
        
        return "redirect:/semesters/" + id;
    }
}
