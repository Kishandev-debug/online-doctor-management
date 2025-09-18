package com.example.doctorapp.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;  // ✅ Correct import
import org.springframework.web.bind.annotation.GetMapping;

import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.entity.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

    @GetMapping("/patient/dashboard")
    public String patientDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/patient/login"; // force login if not in session
        }
        model.addAttribute("user", user); // ✅ Correct usage
        return "patient-dashboard"; // maps to patient-dashboard.html
    }

    @GetMapping("/doctor/dashboard")
    public String doctorDashboard(HttpSession session, Model model) {
        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
        if (doctor == null) {
            return "redirect:/doctor/login";
        }
        model.addAttribute("doctor", doctor); // ✅ Correct usage
        return "doctor-dashboard"; // maps to doctor-dashboard.html
    }
}
