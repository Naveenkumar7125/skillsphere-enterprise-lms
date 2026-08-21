package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class TrainerController {

    // =========================
    // TRAINER DASHBOARD
    // =========================

    @GetMapping("/trainer-dashboard")
    public String trainerDashboard() {

        return "dashboard/trainer-dashboard";
    }

    // =========================
    // VIEW ASSIGNED BATCHES
    // =========================

    @GetMapping("/trainer-batches")
    public String trainerBatches() {

        return "dashboard/trainer-batches";
    }
}