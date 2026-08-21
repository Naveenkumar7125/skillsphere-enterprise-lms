package com.skillsphere.assignment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.skillsphere.assignment.dto.AssignmentSubmissionRequest;
import com.skillsphere.assignment.dto.AssignmentSubmissionResponse;
import com.skillsphere.assignment.service.AssignmentSubmissionService;
import com.skillsphere.auth.entity.Student;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assignment-submissions")
@RequiredArgsConstructor
public class AssignmentSubmissionController {

    private final AssignmentSubmissionService submissionService;

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentSubmissionResponse> getSubmission(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                submissionService.getSubmission(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubmission(
            @PathVariable Long id) {

        submissionService.deleteSubmission(id);

        return ResponseEntity.noContent().build();
    }
}