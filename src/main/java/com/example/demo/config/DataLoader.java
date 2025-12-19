package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.model.User;
import com.example.demo.model.Faculty;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.FacultyRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            UserRepository userRepo,
            FacultyRepository facultyRepo,
            PasswordEncoder encoder) {

        return args -> {
            // === USERS ===
            if (userRepo.findByEmail("student@mru.com") == null) {
                userRepo.save(new User(
                        "student@mru.com",
                        encoder.encode("student123"),
                        "STUDENT"
                ));
            }

            if (userRepo.findByEmail("teacher@mru.com") == null) {
                userRepo.save(new User(
                        "teacher@mru.com",
                        encoder.encode("teacher123"),
                        "TEACHER"
                ));
            }

            if (userRepo.findByEmail("admin@mru.com") == null) {
                userRepo.save(new User(
                        "admin@mru.com",
                        encoder.encode("admin123"),
                        "ADMIN"
                ));
            }

            // === FACULTY SAMPLE DATA ===
            if (facultyRepo.count() == 0) {
                facultyRepo.save(new Faculty("Data Structures", "Dr. Ramesh"));
                facultyRepo.save(new Faculty("Operating Systems", "Ms. Lakshmi"));
                facultyRepo.save(new Faculty("DBMS", "Mr. Karthik"));
                facultyRepo.save(new Faculty("AI", "Dr. Priya"));
                facultyRepo.save(new Faculty("ML", "Dr. Sandeep"));
                facultyRepo.save(new Faculty("Software Engineering", "Ms. Shreya"));
                facultyRepo.save(new Faculty("Computer Networks", "Mr. Arun"));
                facultyRepo.save(new Faculty("Web Technologies", "Ms. Keerthi"));
                facultyRepo.save(new Faculty("Java Programming", "Dr. Ravi"));
                facultyRepo.save(new Faculty("Python Programming", "Dr. Neha"));
                facultyRepo.save(new Faculty("Cloud Computing", "Mr. Imran"));
                facultyRepo.save(new Faculty("Cyber Security", "Ms. Swathi"));
            }

            System.out.println("=== Demo users + faculty loaded ===");
        };
    }
}
