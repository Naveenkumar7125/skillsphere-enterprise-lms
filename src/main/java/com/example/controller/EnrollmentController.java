package com.example.controller;

import com.example.entity.Enrollment;
import com.example.service.EnrollmentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(
            EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // Display all enrollments
    @GetMapping
    public String getAllEnrollments(Model model) {

        model.addAttribute(
                "enrollments",
                enrollmentService.getAllEnrollments()
        );

        return "enrollment/enrollment-list";
    }

    // Show student's enrollments
    @GetMapping("/student/{studentId}")
    public String getEnrollmentsByStudent(
            @PathVariable Long studentId,
            Model model) {

        model.addAttribute(
                "enrollments",
                enrollmentService
                        .getEnrollmentsByStudent(studentId)
        );

        model.addAttribute("studentId", studentId);

        return "enrollment/enrollment-list";
    }

    // Show students enrolled in a course
    @GetMapping("/course/{courseId}")
    public String getEnrollmentsByCourse(
            @PathVariable Long courseId,
            Model model) {

        model.addAttribute(
                "enrollments",
                enrollmentService
                        .getEnrollmentsByCourse(courseId)
        );

        model.addAttribute("courseId", courseId);

        return "enrollment/enrollment-list";
    }

    // Student enrolls in a course
    @PostMapping("/student/{studentId}/course/{courseId}")
    public String enrollStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId,
            Model model) {

        try {

            enrollmentService.enrollStudent(
                    studentId,
                    courseId
            );

            return "redirect:/enrollments/student/"
                    + studentId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "redirect:/courses";
        }
    }

    // View enrollment details
    @GetMapping("/{id}")
    public String getEnrollmentById(
            @PathVariable Long id,
            Model model) {

        Enrollment enrollment =
                enrollmentService.getEnrollmentById(id);

        model.addAttribute(
                "enrollment",
                enrollment
        );

        return "enrollment/enrollment-details";
    }

    // Update enrollment status
    @PostMapping("/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Enrollment enrollment =
                enrollmentService.updateStatus(
                        id,
                        status
                );

        return "redirect:/enrollments/"
                + enrollment.getId();
    }

    // Cancel enrollment
    @PostMapping("/{id}/cancel")
    public String cancelEnrollment(
            @PathVariable Long id) {

        Enrollment enrollment =
                enrollmentService.getEnrollmentById(id);

        enrollmentService.cancelEnrollment(id);

        return "redirect:/enrollments/student/"
                + enrollment.getStudent().getId();
    }

    // Check whether student is enrolled
    @GetMapping("/check")
    @ResponseBody
    public boolean checkEnrollment(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {

        return enrollmentService.isStudentEnrolled(
                studentId,
                courseId
        );
    }
}