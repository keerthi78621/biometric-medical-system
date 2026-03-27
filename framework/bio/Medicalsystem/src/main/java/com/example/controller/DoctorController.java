package com.example.doctorapp.controller;

import com.example.doctorapp.model.Doctor;
import com.example.doctorapp.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping("/dashboard")
    public String doctorDashboard() {
        return "doctor_dashboard";
    }

    @PostMapping("/login")
    public String loginDoctor(@RequestParam String username, @RequestParam String password) {
        Doctor doctor = doctorService.loginDoctor(username, password);
        if (doctor != null) {
            return "redirect:/doctor/dashboard";
        }
        return "redirect:/auth/login";
    }
}