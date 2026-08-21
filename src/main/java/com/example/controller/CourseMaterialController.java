package com.example.controller;

import com.example.entity.CourseMaterial;
import com.example.service.CourseMaterialService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/materials")
public class CourseMaterialController {

    private final CourseMaterialService courseMaterialService;

    public CourseMaterialController(
            CourseMaterialService courseMaterialService) {
        this.courseMaterialService = courseMaterialService;
    }

    // Display all materials
    @GetMapping
    public String getAllMaterials(Model model) {

        model.addAttribute(
                "materials",
                courseMaterialService.getAllMaterials()
        );

        return "material/material-list";
    }

    // Display materials of a particular topic
    @GetMapping("/topic/{topicId}")
    public String getMaterialsByTopic(
            @PathVariable Long topicId,
            Model model) {

        model.addAttribute(
                "materials",
                courseMaterialService.getMaterialsByTopic(topicId)
        );

        model.addAttribute("topicId", topicId);

        return "material/material-list";
    }

    // Show create material form
    @GetMapping("/topic/{topicId}/new")
    public String showCreateMaterialForm(
            @PathVariable Long topicId,
            Model model) {

        model.addAttribute(
                "material",
                new CourseMaterial()
        );

        model.addAttribute("topicId", topicId);

        return "material/material-form";
    }

    // Create material
    @PostMapping("/topic/{topicId}")
    public String createMaterial(
            @PathVariable Long topicId,
            @ModelAttribute("material") CourseMaterial material,
            Model model) {

        try {

            courseMaterialService.createMaterial(
                    topicId,
                    material
            );

            return "redirect:/materials/topic/" + topicId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("topicId", topicId);

            return "material/material-form";
        }
    }

    // View material details
    @GetMapping("/{id}")
    public String getMaterialById(
            @PathVariable Long id,
            Model model) {

        CourseMaterial material =
                courseMaterialService.getMaterialById(id);

        model.addAttribute("material", material);

        return "material/material-details";
    }

    // Show edit material form
    @GetMapping("/{id}/edit")
    public String showEditMaterialForm(
            @PathVariable Long id,
            Model model) {

        CourseMaterial material =
                courseMaterialService.getMaterialById(id);

        model.addAttribute("material", material);

        return "material/material-form";
    }

    // Update material
    @PostMapping("/{id}/update")
    public String updateMaterial(
            @PathVariable Long id,
            @ModelAttribute("material") CourseMaterial material,
            Model model) {

        try {

            CourseMaterial existingMaterial =
                    courseMaterialService.getMaterialById(id);

            courseMaterialService.updateMaterial(
                    id,
                    material
            );

            return "redirect:/materials/topic/"
                    + existingMaterial.getTopic().getId();

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "material/material-form";
        }
    }

    // Delete material
    @GetMapping("/{id}/delete")
    public String deleteMaterial(
            @PathVariable Long id) {

        CourseMaterial material =
                courseMaterialService.getMaterialById(id);

        Long topicId =
                material.getTopic().getId();

        courseMaterialService.deleteMaterial(id);

        return "redirect:/materials/topic/" + topicId;
    }

    // Filter materials by type
    @GetMapping("/type/{materialType}")
    public String getMaterialsByType(
            @PathVariable String materialType,
            Model model) {

        model.addAttribute(
                "materials",
                courseMaterialService
                        .getMaterialsByType(materialType)
        );

        model.addAttribute(
                "materialType",
                materialType
        );

        return "material/material-list";
    }
}