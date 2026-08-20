package com.skillsphere.examination.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillsphere.common.dto.ApiResponse;
import com.skillsphere.examination.dto.ExamResultResponse;
import com.skillsphere.examination.service.ExamResultService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/exam-results")
@RequiredArgsConstructor
public class ExamResultController {

    private final ExamResultService examResultService;

    @GetMapping("/attempt/{attemptId}")
    public ResponseEntity<ApiResponse<ExamResultResponse>> getResultByAttemptId(
            @PathVariable Long attemptId) {

        ExamResultResponse response =
                examResultService.getResultByAttemptId(attemptId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exam result retrieved successfully",
                        response
                )
        );
    }
}