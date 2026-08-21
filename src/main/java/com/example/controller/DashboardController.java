package com.example.controller;

import com.example.entity.User;
import com.example.service.AuthService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final AuthService authService;

    public DashboardController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            Authentication authentication,
            Model model) {

        String username = authentication.getName();

        User user = authService.findByUsername(username);

        model.addAttribute("user", user);

        String role = user.getRole().name();

        if (role.equals("ADMIN")) {
            return "redirect:/dashboard/admin-dashboard";
        }

        if (role.equals("TRAINER")) {
            return "redirect:/dashboard/trainer-dashboard";
        }

        if (role.equals("STUDENT")) {
            return "redirect:/dashboard/student-dashboard";
        }

        return "redirect:/login";
    }
}