package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.repository.FacultyRepository;

@Controller
public class HomeController {

    @Autowired
    private FacultyRepository facultyRepository;

    // Public landing page
    @GetMapping("/")
    public String portalHome() {
        return "home";   // home.html
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ⭐ Public Academics page
    @GetMapping("/academic")
    public String academicPage() {
        return "academic";   // academic.html  (same as file name)
    }

    // Public Exams page
    @GetMapping("/exams")
    public String examsPage() {
        return "exams";
    }

    // Public Facilities page
    @GetMapping("/facilities")
    public String facilitiesPage() {
        return "facilities";
    }

    // After login – role dashboards
    @GetMapping("/home")
    public String dashboard(Authentication auth, Model model) {

        String role  = auth.getAuthorities().iterator().next().getAuthority();
        String email = auth.getName();

        model.addAttribute("email", email);
        model.addAttribute("role", role);

        if ("ROLE_STUDENT".equals(role)) {
            return "student-home";
        } else if ("ROLE_TEACHER".equals(role)) {
            return "teacher-home";
        } else {
            return "admin-home";
        }
    }

    // Student-only academics (optional)
    @GetMapping("/student/academics")
    public String studentAcademics(Model model) {
        model.addAttribute("facultyList", facultyRepository.findAll());
        return "student-academics";
    }
}
