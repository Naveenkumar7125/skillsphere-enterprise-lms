package com.skillsphere.assignment.mapper;

import org.springframework.stereotype.Component;

import com.skillsphere.assignment.dto.AssignmentRequest;
import com.skillsphere.assignment.dto.AssignmentResponse;
import com.skillsphere.assignment.entity.Assignment;

@Component
public class AssignmentMapper {

    public AssignmentResponse toResponse(Assignment assignment) {

        AssignmentResponse response = new AssignmentResponse();

        response.setId(assignment.getId());
        response.setTitle(assignment.getTitle());
        response.setDescription(assignment.getDescription());

        if (assignment.getCourse() != null) {
            response.setCourseId(assignment.getCourse().getId());
        }

        if (assignment.getBatch() != null) {
            response.setBatchId(assignment.getBatch().getId());
        }

        if (assignment.getTrainer() != null) {
            response.setTrainerId(assignment.getTrainer().getId());
        }

        response.setDifficulty(assignment.getDifficulty());
        response.setDeadline(assignment.getDeadline());
        response.setMaximumMarks(assignment.getMaximumMarks());
        response.setStatus(assignment.getStatus());
        response.setCreatedAt(assignment.getCreatedAt());
        response.setUpdatedAt(assignment.getUpdatedAt());

        return response;
    }
}