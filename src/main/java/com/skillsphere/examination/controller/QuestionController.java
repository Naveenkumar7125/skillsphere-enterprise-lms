package com.skillsphere.examination.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillsphere.common.dto.ApiResponse;
import com.skillsphere.examination.dto.CreateQuestionRequest;
import com.skillsphere.examination.dto.QuestionResponse;
import com.skillsphere.examination.service.QuestionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    /**
     * Create a new question with options.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<QuestionResponse>> createQuestion(
            @Valid @RequestBody CreateQuestionRequest request) {

        QuestionResponse response = questionService.createQuestion(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Question created successfully",
                        response
                ));
    }

    /**
     * Get a question by ID.
     */
    @GetMapping("/{questionId}")
    public ResponseEntity<ApiResponse<QuestionResponse>> getQuestionById(
            @PathVariable Long questionId) {

        QuestionResponse response = questionService.getQuestionById(questionId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Question retrieved successfully",
                        response
                )
        );
    }

    /**
     * Get all questions for an exam.
     *
     * Example:
     * GET /api/v1/questions/exam/1
     */
    @GetMapping("/exam/{examId}")
    public ResponseEntity<ApiResponse<List<QuestionResponse>>> getQuestionsByExam(
            @PathVariable Long examId) {

        List<QuestionResponse> responses =
                questionService.getQuestionsByExam(examId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Questions retrieved successfully",
                        responses
                )
        );
    }

    /**
     * Get all questions.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<QuestionResponse>>> getAllQuestions() {

        List<QuestionResponse> responses =
                questionService.getAllQuestions();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Questions retrieved successfully",
                        responses
                )
        );
    }

    /**
     * Update a question.
     */
    @PutMapping("/{questionId}")
    public ResponseEntity<ApiResponse<QuestionResponse>> updateQuestion(
            @PathVariable Long questionId,
            @Valid @RequestBody CreateQuestionRequest request) {

        QuestionResponse response =
                questionService.updateQuestion(questionId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Question updated successfully",
                        response
                )
        );
    }

    /**
     * Delete a question.
     */
    @DeleteMapping("/{questionId}")
    public ResponseEntity<ApiResponse<Void>> deleteQuestion(
            @PathVariable Long questionId) {

        questionService.deleteQuestion(questionId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Question deleted successfully",
                        null
                )
        );
    }
}