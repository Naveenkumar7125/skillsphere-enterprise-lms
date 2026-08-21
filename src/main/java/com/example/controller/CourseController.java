package com.example.controller;

import com.example.entity.Course;
import com.example.service.CourseService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Display all courses
    @GetMapping
    public String getAllCourses(Model model) {

        return "course/course-list";
    }

    // Show create course page
    @GetMapping("/new")
    public String showCreateCourseForm(Model model) {

        model.addAttribute("course", new Course());

        return "course/course-form";
    }

    @PostMapping("/create-course")
    public String createCourse(
            @ModelAttribute("course") Course course,
            Model model) {

        try {

            courseService.createCourse(course);

            return "redirect:/courses";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "course/course-form";
        }
    }

    // View course details
    @GetMapping("/{id}")
    public String getCourseById(
            @PathVariable Long id,
            Model model) {

        Course course = courseService.getCourseById(id);

        model.addAttribute("course", course);

        return "course/course-details";
    }

    // Show edit course page
    @GetMapping("/{id}/edit")
    public String showEditCourseForm(
            @PathVariable Long id,
            Model model) {

        Course course = courseService.getCourseById(id);

        model.addAttribute("course", course);

        return "course/course-form";
    }

    // Update course
    @PostMapping("/{id}/update")
    public String updateCourse(
            @PathVariable Long id,
            @ModelAttribute("course") Course course,
            Model model) {

        try {

            courseService.updateCourse(id, course);

            return "redirect:/courses";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "course/course-form";
        }
    }

    // Delete course
    @GetMapping("/{id}/delete")
    public String deleteCourse(
            @PathVariable Long id) {

        courseService.deleteCourse(id);

        return "redirect:/courses";
    }

    // Search courses
    @GetMapping("/search")
    public String searchCourses(
            @RequestParam String title,
            Model model) {

        model.addAttribute(
                "courses",
                courseService.searchCourses(title)
        );

        model.addAttribute("searchTitle", title);

        return "course/course-list";
    }

    // Filter courses by category
    @GetMapping("/category/{category}")
    public String getCoursesByCategory(
            @PathVariable String category,
            Model model) {

        model.addAttribute(
                "courses",
                courseService.getCoursesByCategory(category)
        );

        model.addAttribute("category", category);

        return "course/course-list";
    }
}
