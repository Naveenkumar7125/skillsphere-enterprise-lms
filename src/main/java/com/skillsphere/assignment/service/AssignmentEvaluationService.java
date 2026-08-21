package com.skillsphere.assignment.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillsphere.assignment.dto.AssignmentEvaluationRequest;
import com.skillsphere.assignment.dto.AssignmentEvaluationResponse;
import com.skillsphere.assignment.entity.AssignmentEvaluation;
import com.skillsphere.assignment.entity.AssignmentSubmission;
import com.skillsphere.assignment.enums.SubmissionStatus;
import com.skillsphere.assignment.mapper.AssignmentEvaluationMapper;
import com.skillsphere.assignment.repository.AssignmentEvaluationRepository;
import com.skillsphere.assignment.repository.AssignmentSubmissionRepository;
import com.skillsphere.auth.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentEvaluationService {

    private final AssignmentEvaluationRepository evaluationRepository;
    private final AssignmentSubmissionRepository submissionRepository;
    private final AssignmentEvaluationMapper evaluationMapper;

    /*
     * Evaluate submission
     */
    public AssignmentEvaluationResponse evaluateSubmission(
            AssignmentEvaluationRequest request,
            User evaluator) {

        AssignmentSubmission submission =
                submissionRepository.findById(
                        request.getSubmissionId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Submission not found with id: "
                                        + request.getSubmissionId()));

        /*
         * One submission can have only one evaluation
         */
        AssignmentEvaluation evaluation =
                evaluationRepository
                        .findAll()
                        .stream()
                        .filter(item ->
                                item.getSubmission()
                                        .getId()
                                        .equals(submission.getId()))
                        .findFirst()
                        .orElse(new AssignmentEvaluation());

        evaluation.setSubmission(submission);
        evaluation.setEvaluator(evaluator);
        evaluation.setMarks(request.getMarks());
        evaluation.setFeedback(request.getFeedback());
        evaluation.setEvaluatedAt(LocalDateTime.now());

        /*
         * Change submission status
         */
        submission.setStatus(SubmissionStatus.EVALUATED);

        submissionRepository.save(submission);

        AssignmentEvaluation saved =
                evaluationRepository.save(evaluation);

        return evaluationMapper.toResponse(saved);
    }

    /*
     * Get evaluation
     */
    @Transactional(readOnly = true)
    public AssignmentEvaluationResponse getEvaluation(
            Long id) {

        AssignmentEvaluation evaluation =
                evaluationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Evaluation not found with id: "
                                        + id));

        return evaluationMapper.toResponse(evaluation);
    }

    /*
     * Delete evaluation
     */
    public void deleteEvaluation(Long id) {

        if (!evaluationRepository.existsById(id)) {
            throw new RuntimeException(
                    "Evaluation not found with id: " + id);
        }

        evaluationRepository.deleteById(id);
    }
}