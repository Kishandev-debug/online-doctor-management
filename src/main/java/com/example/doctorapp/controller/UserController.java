package com.example.doctorapp.controller;

import com.example.doctorapp.entity.User;
import com.example.doctorapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patient")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Show registration form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Handle registration
    @PostMapping("/register")
    public String registerPatient(@ModelAttribute User user, Model model) {
//        user.setPassword(passwordEncoder.encode(user.getPassword())); // hash password
    	user.setPassword(user.getPassword());
        userRepository.save(user);

        model.addAttribute("message", "Patient registered successfully!");
        return "register";
    }
}
