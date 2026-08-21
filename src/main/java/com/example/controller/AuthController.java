package com.example.controller;

import com.example.dto.RegisterRequest;
import com.example.service.AuthService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Show Login Page
    @GetMapping("/login")
    public String loginPage() {
        return "login/login";
    }

    // Show Registration Page
    @GetMapping("/register")
    public String registerPage() {
    	System.out.println("rea  controller");
        return "register/register";
    }

    // Student Registration
    @PostMapping("/register")
    public String registerStudent(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        try {

            RegisterRequest request = new RegisterRequest();

            request.setUsername(username);
            request.setPassword(password);

            authService.registerStudent(request);

            model.addAttribute(
                    "success",
                    "Registration successful. Please login."
            );

            return "login/login";

        } catch (RuntimeException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            return "register/register";
        }
    }
    
    // Logout
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login?logout";
    }
}