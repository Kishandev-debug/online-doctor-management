package com.example.doctorapp.controller;

import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Show registration form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-register";
    }

    // Handle registration
    @PostMapping("/register")
    public String registerDoctor(@ModelAttribute Doctor doctor, Model model) {
        doctor.setPassword(passwordEncoder.encode(doctor.getPassword())); // hash password
        doctorRepository.save(doctor);

        model.addAttribute("message", "Doctor registered successfully!");
        return "doctor-register";
    }

    // ✅ Doctor dashboard after login
//    @GetMapping("/dashboard")
//    public String doctorDashboard(HttpSession session, Model model) {
//        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
//        if (doctor == null) {
//            return "redirect:/doctor/login"; // not logged in, back to login
//        }
//
//        model.addAttribute("doctor", doctor);
//        // later we can load appointments assigned to this doctor
//        return "doctor-dashboard"; 
//    }
//    
    
//    @PostMapping("/login")
//    public String loginPatient(@RequestParam String email,
//                               @RequestParam String password,
//                               HttpSession session,
//                               Model model) {
//        Patient user = patientRepository.findByEmail(email);
//        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
//            session.setAttribute("loggedInUser", user);
//            return "redirect:/patient/dashboard"; // Redirect to controller method
//        } else {
//            model.addAttribute("error", "Invalid credentials");
//            return "patient-login"; // Show login page again
//        }
//    }
    
    
    
    
    
}
