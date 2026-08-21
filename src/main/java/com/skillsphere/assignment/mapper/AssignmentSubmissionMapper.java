package com.skillsphere.assignment.mapper;

import org.springframework.stereotype.Component;

import com.skillsphere.assignment.dto.AssignmentSubmissionResponse;
import com.skillsphere.assignment.entity.AssignmentSubmission;

@Component
public class AssignmentSubmissionMapper {

    public AssignmentSubmissionResponse toResponse(
            AssignmentSubmission submission) {

        AssignmentSubmissionResponse response =
                new AssignmentSubmissionResponse();

        response.setId(submission.getId());

        if (submission.getAssignment() != null) {
            response.setAssignmentId(
                    submission.getAssignment().getId());
        }

        if (submission.getStudent() != null) {
            response.setStudentId(
                    submission.getStudent().getId());
        }

        response.setVersion(submission.getVersion());
        response.setFilePath(submission.getFilePath());
        response.setSubmittedAt(submission.getSubmittedAt());
        response.setStatus(submission.getStatus());

        return response;
    }
}