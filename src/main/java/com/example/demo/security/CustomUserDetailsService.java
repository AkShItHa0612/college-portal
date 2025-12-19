package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        System.out.println(">>> Trying to authenticate: " + email);

        User user = repo.findByEmail(email);

        if (user == null) {
            System.out.println(">>> User NOT found in DB: " + email);
            throw new UsernameNotFoundException("User not found");
        }

        System.out.println(">>> User found. Role = " + user.getRole());
        System.out.println(">>> Encoded password in DB = " + user.getPassword());

        return new CustomUserDetails(user);
    }
}
