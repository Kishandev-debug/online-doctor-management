//package com.example.doctorapp.controller;
//
//import com.example.doctorapp.entity.Doctor;
//import com.example.doctorapp.entity.User;
//import com.example.doctorapp.repository.DoctorRepository;
//import com.example.doctorapp.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//public class AuthController {
//
//    @Autowired
//    private DoctorRepository doctorRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    // Doctor login form
//    @GetMapping("/doctor/login")
//    public String showDoctorLoginForm() {
//        return "doctor-login";
//    }
//
//    // Handle doctor login
//    @PostMapping("/doctor/login")
//    public String doctorLogin(@RequestParam String email,
//                              @RequestParam String password,
//                              Model model) {
//        Doctor doctor = doctorRepository.findByEmail(email);
//
//        if (doctor != null && passwordEncoder.matches(password, doctor.getPassword())) {
//            model.addAttribute("doctor", doctor);
//            return "doctor-dashboard"; // success
//        }
//
//        model.addAttribute("error", "Invalid email or password!");
//        return "doctor-login";
//    }
//
//    // Patient login form
//    @GetMapping("/patient/login")
//    public String showPatientLoginForm() {
//        return "patience";
//    }
//
//    // Handle patient login
//    @PostMapping("/patient/login")
//    public String patientLogin(@RequestParam String email,
//                               @RequestParam String password,
//                               Model model) {
//        User user = userRepository.findByEmail(email);
//
//        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
//            model.addAttribute("user", user);
//            return "patient-dashboard"; // success
//        }
//
//        model.addAttribute("error", "Invalid email or password!");
//        return "patient-login";
//    }
//}



package com.example.doctorapp.controller;

import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.entity.User;
import com.example.doctorapp.repository.DoctorRepository;
import com.example.doctorapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ===================== Doctor Login =====================
    @GetMapping("/doctor/login")
    public String showDoctorLoginForm() {
        return "doctor-login"; // doctor-login.html
    }

//    @PostMapping("/doctor/login")
//    public String doctorLogin(@RequestParam String email,
//                              @RequestParam String password,
//                              HttpSession session,
//                              Model model) {
//        Doctor doctor = doctorRepository.findByEmail(email);
//
//        if (doctor != null && passwordEncoder.matches(password, doctor.getPassword())) {
//            session.setAttribute("loggedInDoctor", doctor); // store in session
//            return "redirect:/doctor/dashboard"; // ✅ use redirect to controller mapping
//        }
//
//        model.addAttribute("error", "Invalid email or password!");
//        return "doctor-login"; // back to login page
//    }

    // ===================== Patient Login =====================
    @GetMapping("/patient/login")
    public String showPatientLoginForm() {
        return "patience"; // ✅ fixed (not "patience")
    }

    @PostMapping("/patient/login")
    public String patientLogin(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {
        User user = userRepository.findByEmail(email);
        System.out.println(user);

//        if (user != null && passwordEncoder.matches(password, user.getPassword())) {

            if (user != null && password.equals(user.getPassword())) {
            session.setAttribute("loggedInUser", user); // store in session
            System.out.println("logged in");
            return "redirect:/patient/dashboard"; // ✅ match DashboardController
        }

        model.addAttribute("error", "Invalid email or password!");
        System.out.println("not logged ion");
        return "patience"; // back to login page
    }
}
