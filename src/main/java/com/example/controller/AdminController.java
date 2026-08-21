package com.example.controller;

import com.example.dto.RegisterRequest;
import com.example.service.AuthService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/dashboard")
public class AdminController {

	private final AuthService authService;

	public AdminController(AuthService authService) {
		this.authService = authService;
	}
	// =========================
	// ADMIN DASHBOARD
	// =========================

	@GetMapping("/admin-dashboard")
	public String adminDashboard() {

		return "dashboard/admin-dashboard";
	}

	// =========================
	// CREATE TRAINER PAGE
	// =========================
	@GetMapping("/create-trainer")
	public String createTrainerPage(Model model) {

	    System.out.println("creation page");

	    return "trainer/create-trainer";
	}


	// =========================
	// CREATE TRAINER
	// =========================

	@PostMapping("/create-trainer")
	public String createTrainer(
	        @RequestParam("username") String username,
	        @RequestParam("password") String password,
	        Model model) {

	    try {

	        System.out.println("save");

	        RegisterRequest request = new RegisterRequest();

	        request.setUsername(username);
	        request.setPassword(password);

	        authService.createTrainer(request);

	        return "redirect:/dashboard";

	    } catch (RuntimeException e) {

	        e.printStackTrace();

	        model.addAttribute("error", e.getMessage());

	        return "trainer/create-trainer";
	    }
	}
}