package com.example.doctorapp.controller;

import com.example.doctorapp.model.Doctor;
import com.example.doctorapp.model.User;
import com.example.doctorapp.service.DoctorService;
import com.example.doctorapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/doctor/register")
    public String registerDoctor(@RequestParam String username, @RequestParam String password,
            @RequestParam String email) {
        Doctor doctor = new Doctor();
        doctor.setUsername(username);
        doctor.setPassword(password);
        doctor.setEmail(email);
        doctorService.registerDoctor(doctor);
        return "redirect:/auth/login";
    }

    @PostMapping("/user/register")
    public String registerUser(@RequestParam String username, @RequestParam String password,
            @RequestParam String email) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        userService.registerUser(user);
        return "redirect:/auth/login";
    }
}