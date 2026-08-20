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
import com.skillsphere.examination.dto.CreateExamRequest;
import com.skillsphere.examination.dto.ExamResponse;
import com.skillsphere.examination.service.ExamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<ExamResponse>> createExam(
            @Valid @RequestBody CreateExamRequest request) {

        ExamResponse response = examService.createExam(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Exam created successfully",
                        response
                ));
    }
    @GetMapping("/{examId}")
    public ResponseEntity<ApiResponse<ExamResponse>> getExamById(
            @PathVariable Long examId) {

        ExamResponse response = examService.getExamById(examId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exam retrieved successfully",
                        response
                )
        );
    }@GetMapping
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getAllExams() {

        List<ExamResponse> responses = examService.getAllExams();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exams retrieved successfully",
                        responses
                )
        );
    }
    @PutMapping("/{examId}")
    public ResponseEntity<ApiResponse<ExamResponse>> updateExam(
            @PathVariable Long examId,
            @Valid @RequestBody CreateExamRequest request) {

        ExamResponse response = examService.updateExam(examId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exam updated successfully",
                        response
                )
        );
    }@DeleteMapping("/{examId}")
    public ResponseEntity<ApiResponse<Void>> deleteExam(
            @PathVariable Long examId) {

        examService.deleteExam(examId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Exam deleted successfully",
                        null
                )
        );
    }

}