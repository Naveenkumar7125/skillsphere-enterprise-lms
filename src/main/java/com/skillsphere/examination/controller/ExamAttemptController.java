package com.skillsphere.examination.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillsphere.common.dto.ApiResponse;
import com.skillsphere.examination.dto.ExamAttemptRequest;
import com.skillsphere.examination.dto.ExamAttemptResponse;
import com.skillsphere.examination.service.ExamAttemptService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/exam-attempts")
@RequiredArgsConstructor
public class ExamAttemptController {

    private final ExamAttemptService examAttemptService;

    /**
     * Start a new exam attempt.
     *
     * POST /api/v1/exam-attempts
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ExamAttemptResponse>> startAttempt(
            @Valid @RequestBody ExamAttemptRequest request) {

        ExamAttemptResponse response =
                examAttemptService.startAttempt(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Exam attempt started successfully",
                        response
                ));
    }

    /**
     * Get an exam attempt.
     *
     * GET /api/v1/exam-attempts/{attemptId}
     */
    @GetMapping("/{attemptId}")
    public ResponseEntity<ApiResponse<ExamAttemptResponse>> getAttemptById(
            @PathVariable Long attemptId) {

        ExamAttemptResponse response =
                examAttemptService.getAttemptById(attemptId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exam attempt retrieved successfully",
                        response
                )
        );
    }

    /**
     * Submit an exam attempt.
     *
     * POST /api/v1/exam-attempts/{attemptId}/submit
     */
    @PostMapping("/{attemptId}/submit")
    public ResponseEntity<ApiResponse<ExamAttemptResponse>> submitAttempt(
            @PathVariable Long attemptId) {

        ExamAttemptResponse response =
                examAttemptService.submitAttempt(attemptId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exam attempt submitted successfully",
                        response
                )
        );
    }
}