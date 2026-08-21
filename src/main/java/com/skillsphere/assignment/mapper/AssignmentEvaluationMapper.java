package com.skillsphere.assignment.mapper;

import org.springframework.stereotype.Component;

import com.skillsphere.assignment.dto.AssignmentEvaluationResponse;
import com.skillsphere.assignment.entity.AssignmentEvaluation;

@Component
public class AssignmentEvaluationMapper {

    public AssignmentEvaluationResponse toResponse(
            AssignmentEvaluation evaluation) {

        AssignmentEvaluationResponse response =
                new AssignmentEvaluationResponse();

        response.setId(evaluation.getId());

        if (evaluation.getSubmission() != null) {
            response.setSubmissionId(
                    evaluation.getSubmission().getId());
        }

        if (evaluation.getEvaluator() != null) {
            response.setEvaluatorId(
                    evaluation.getEvaluator().getId());
        }

        response.setMarks(evaluation.getMarks());
        response.setFeedback(evaluation.getFeedback());
        response.setEvaluatedAt(evaluation.getEvaluatedAt());

        return response;
    }
}