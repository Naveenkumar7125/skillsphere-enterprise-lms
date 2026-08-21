package com.example.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Course Exception
    @ExceptionHandler(CourseNotFoundException.class)
    public String handleCourseNotFoundException(
            CourseNotFoundException ex,
            Model model) {

        model.addAttribute("error", ex.getMessage());

        return "error/error";
    }

    // Enrollment Exception
    @ExceptionHandler(EnrollmentException.class)
    public String handleEnrollmentException(
            EnrollmentException ex,
            Model model) {

        model.addAttribute("error", ex.getMessage());

        return "error/error";
    }

    // Batch Exception
    @ExceptionHandler(BatchException.class)
    public String handleBatchException(
            BatchException ex,
            Model model) {

        model.addAttribute("error", ex.getMessage());

        return "error/error";
    }

    // General Exception
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(
            Exception ex,
            Model model) {

        model.addAttribute(
                "error",
                "Something went wrong. Please try again."
        );

        return "error/error";
    }
}