package com.skillsphere.examination.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.skillsphere.common.dto.ApiResponse;
import com.skillsphere.examination.dto.SubmitAnswerRequest;
import com.skillsphere.examination.service.AnswerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/exam-attempts/{attemptId}/answers")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerService answerService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> submitAnswer(
            @PathVariable Long attemptId,
            @Valid @RequestBody SubmitAnswerRequest request) {

        answerService.submitAnswer(attemptId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Answer submitted successfully",
                        null
                )
        );
    }
}