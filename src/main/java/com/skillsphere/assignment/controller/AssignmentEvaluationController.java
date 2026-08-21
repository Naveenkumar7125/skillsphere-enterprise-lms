package com.skillsphere.assignment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.skillsphere.assignment.dto.AssignmentEvaluationResponse;
import com.skillsphere.assignment.service.AssignmentEvaluationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assignment-evaluations")
@RequiredArgsConstructor
public class AssignmentEvaluationController {

    private final AssignmentEvaluationService evaluationService;

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentEvaluationResponse> getEvaluation(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                evaluationService.getEvaluation(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvaluation(
            @PathVariable Long id) {

        evaluationService.deleteEvaluation(id);

        return ResponseEntity.noContent().build();
    }
}