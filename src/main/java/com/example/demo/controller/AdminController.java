package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Admin dashboard (we'll link this from /home)
    @GetMapping("/home")
    public String adminHome() {
        return "admin-home";
    }

    // List all users & show create-user form
    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userRepository.findAll();
        model.addAttribute("users", users);
        model.addAttribute("newUser", new User());  // for the form
        return "admin-users";
    }

    // Create a new user
    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute("newUser") User user) {

        // encode password before saving
        String encoded = passwordEncoder.encode(user.getPassword());
        user.setPassword(encoded);

        // Normalize role to upper-case (STUDENT / TEACHER / ADMIN)
        user.setRole(user.getRole().toUpperCase());

        userRepository.save(user);

        return "redirect:/admin/users";
    }

    // Delete user by id
    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/admin/users";
    }
}
