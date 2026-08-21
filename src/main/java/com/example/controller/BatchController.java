package com.example.controller;

import com.example.entity.Batch;
import com.example.service.BatchAllocationService;
import com.example.service.BatchService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/batches")
public class BatchController {

    private final BatchService batchService;
    private final BatchAllocationService batchAllocationService;

    public BatchController(
            BatchService batchService,
            BatchAllocationService batchAllocationService) {

        this.batchService = batchService;
        this.batchAllocationService = batchAllocationService;
    }

    // Display all batches
    @GetMapping
    public String getAllBatches(Model model) {

        model.addAttribute(
                "batches",
                batchService.getAllBatches()
        );

        return "batch/batch-list";
    }

    // Display batches for a course
    @GetMapping("/course/{courseId}")
    public String getBatchesByCourse(
            @PathVariable Long courseId,
            Model model) {

        model.addAttribute(
                "batches",
                batchService.getBatchesByCourse(courseId)
        );

        model.addAttribute("courseId", courseId);

        return "batch/batch-list";
    }

    // Show create batch form
    @GetMapping("/course/{courseId}/new")
    public String showCreateBatchForm(
            @PathVariable Long courseId,
            Model model) {

        model.addAttribute("batch", new Batch());
        model.addAttribute("courseId", courseId);

        return "batch/batch-form";
    }

    // Create batch
    @PostMapping("/course/{courseId}")
    public String createBatch(
            @PathVariable Long courseId,
            @ModelAttribute("batch") Batch batch,
            Model model) {

        try {

            batchService.createBatch(
                    courseId,
                    batch
            );

            return "redirect:/batches/course/" + courseId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("courseId", courseId);

            return "batch/batch-form";
        }
    }

    // View batch details
    @GetMapping("/{id}")
    public String getBatchById(
            @PathVariable Long id,
            Model model) {

        Batch batch = batchService.getBatchById(id);

        model.addAttribute("batch", batch);

        model.addAttribute(
                "students",
                batchAllocationService.getStudentsByBatch(id)
        );

        model.addAttribute(
                "trainers",
                batchAllocationService.getTrainersByBatch(id)
        );

        return "batch/batch-details";
    }

    // Show edit batch form
    @GetMapping("/{id}/edit")
    public String showEditBatchForm(
            @PathVariable Long id,
            Model model) {

        Batch batch = batchService.getBatchById(id);

        model.addAttribute("batch", batch);

        return "batch/batch-form";
    }

    // Update batch
    @PostMapping("/{id}/update")
    public String updateBatch(
            @PathVariable Long id,
            @ModelAttribute("batch") Batch batch,
            Model model) {

        try {

            Batch existingBatch =
                    batchService.getBatchById(id);

            batchService.updateBatch(id, batch);

            return "redirect:/batches/course/"
                    + existingBatch.getCourse().getId();

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "batch/batch-form";
        }
    }

    // Delete batch
    @GetMapping("/{id}/delete")
    public String deleteBatch(
            @PathVariable Long id) {

        Batch batch = batchService.getBatchById(id);

        Long courseId = batch.getCourse().getId();

        batchService.deleteBatch(id);

        return "redirect:/batches/course/" + courseId;
    }

    // Assign student to batch
    @PostMapping("/{batchId}/students/{studentId}")
    public String assignStudent(
            @PathVariable Long batchId,
            @PathVariable Long studentId,
            Model model) {

        try {

            batchAllocationService.assignStudentToBatch(
                    batchId,
                    studentId
            );

            return "redirect:/batches/" + batchId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "redirect:/batches/" + batchId;
        }
    }

    // Assign trainer to batch
    @PostMapping("/{batchId}/trainers/{trainerId}")
    public String assignTrainer(
            @PathVariable Long batchId,
            @PathVariable Long trainerId,
            Model model) {

        try {

            batchAllocationService.assignTrainerToBatch(
                    batchId,
                    trainerId
            );

            return "redirect:/batches/" + batchId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "redirect:/batches/" + batchId;
        }
    }

    // Remove student from batch
    @PostMapping("/{batchId}/students/{studentId}/remove")
    public String removeStudent(
            @PathVariable Long batchId,
            @PathVariable Long studentId) {

        batchAllocationService.removeStudentFromBatch(
                batchId,
                studentId
        );

        return "redirect:/batches/" + batchId;
    }

    // Remove trainer from batch
    @PostMapping("/{batchId}/trainers/{trainerId}/remove")
    public String removeTrainer(
            @PathVariable Long batchId,
            @PathVariable Long trainerId) {

        batchAllocationService.removeTrainerFromBatch(
                batchId,
                trainerId
        );

        return "redirect:/batches/" + batchId;
    }

    // Get batches by status
    @GetMapping("/status/{status}")
    public String getBatchesByStatus(
            @PathVariable String status,
            Model model) {

        model.addAttribute(
                "batches",
                batchService.getBatchesByStatus(status)
        );

        model.addAttribute("status", status);

        return "batch/batch-list";
    }
}