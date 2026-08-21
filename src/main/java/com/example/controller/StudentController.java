package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class StudentController {

    // =========================
    // STUDENT DASHBOARD
    // =========================

    @GetMapping("/student-dashboard")
    public String studentDashboard() {

        return "dashboard/student-dashboard";
    }

    // =========================
    // VIEW COURSES
    // =========================

    @GetMapping("/student-courses")
    public String studentCourses() {

        return "dashboard/student-courses";
    }

    // =========================
    // VIEW ENROLLMENTS
    // =========================

    @GetMapping("/student-enrollments")
    public String studentEnrollments() {

        return "dashboard/student-enrollments";
    }

    // =========================
    // VIEW ASSIGNED BATCH
    // =========================

    @GetMapping("/student-batch")
    public String studentBatch() {

        return "dashboard/student-batch";
    }
}