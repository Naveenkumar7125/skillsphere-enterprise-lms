package com.example.controller;

import com.example.entity.CourseModule;
import com.example.service.CourseModuleService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/modules")
public class CourseModuleController {

    private final CourseModuleService courseModuleService;

    public CourseModuleController(CourseModuleService courseModuleService) {
        this.courseModuleService = courseModuleService;
    }

    // Display all modules
    @GetMapping
    public String getAllModules(Model model) {

        model.addAttribute(
                "modules",
                courseModuleService.getAllModules()
        );

        return "module/module-list";
    }

    // Display modules of a particular course
    @GetMapping("/course/{courseId}")
    public String getModulesByCourse(
            @PathVariable Long courseId,
            Model model) {

        model.addAttribute(
                "modules",
                courseModuleService.getModulesByCourse(courseId)
        );

        model.addAttribute("courseId", courseId);

        return "module/module-list";
    }

    // Show create module form
    @GetMapping("/course/{courseId}/new")
    public String showCreateModuleForm(
            @PathVariable Long courseId,
            Model model) {

        model.addAttribute("module", new CourseModule());
        model.addAttribute("courseId", courseId);

        return "module/module-form";
    }

    // Create module
    @PostMapping("/course/{courseId}")
    public String createModule(
            @PathVariable Long courseId,
            @ModelAttribute("module") CourseModule courseModule,
            Model model) {

        try {

            courseModuleService.createModule(
                    courseId,
                    courseModule
            );

            return "redirect:/modules/course/" + courseId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("courseId", courseId);

            return "module/module-form";
        }
    }

    // View module details
    @GetMapping("/{id}")
    public String getModuleById(
            @PathVariable Long id,
            Model model) {

        CourseModule module =
                courseModuleService.getModuleById(id);

        model.addAttribute("module", module);

        return "module/module-details";
    }

    // Show edit module form
    @GetMapping("/{id}/edit")
    public String showEditModuleForm(
            @PathVariable Long id,
            Model model) {

        CourseModule module =
                courseModuleService.getModuleById(id);

        model.addAttribute("module", module);

        return "module/module-form";
    }

    // Update module
    @PostMapping("/{id}/update")
    public String updateModule(
            @PathVariable Long id,
            @ModelAttribute("module") CourseModule courseModule,
            Model model) {

        try {

            CourseModule existingModule =
                    courseModuleService.getModuleById(id);

            courseModuleService.updateModule(
                    id,
                    courseModule
            );

            return "redirect:/modules/course/"
                    + existingModule.getCourse().getId();

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "module/module-form";
        }
    }

    // Delete module
    @GetMapping("/{id}/delete")
    public String deleteModule(
            @PathVariable Long id) {

        CourseModule module =
                courseModuleService.getModuleById(id);

        Long courseId = module.getCourse().getId();

        courseModuleService.deleteModule(id);

        return "redirect:/modules/course/" + courseId;
    }
}