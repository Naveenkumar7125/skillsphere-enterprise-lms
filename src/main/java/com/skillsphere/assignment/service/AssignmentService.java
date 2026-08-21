package com.skillsphere.assignment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillsphere.assignment.dto.AssignmentRequest;
import com.skillsphere.assignment.dto.AssignmentResponse;
import com.skillsphere.assignment.entity.Assignment;
import com.skillsphere.assignment.enums.AssignmentStatus;
import com.skillsphere.assignment.mapper.AssignmentMapper;
import com.skillsphere.assignment.repository.AssignmentRepository;
import com.skillsphere.auth.entity.Trainer;
import com.skillsphere.batch.entity.Batch;
import com.skillsphere.course.entity.Course;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final AssignmentMapper assignmentMapper;

    /*
     * Create assignment
     */
    public AssignmentResponse createAssignment(
            AssignmentRequest request,
            Course course,
            Batch batch,
            Trainer trainer) {

        Assignment assignment = new Assignment();

        assignment.setTitle(request.getTitle());
        assignment.setDescription(request.getDescription());
        assignment.setCourse(course);
        assignment.setBatch(batch);
        assignment.setTrainer(trainer);
        assignment.setDifficulty(request.getDifficulty());
        assignment.setDeadline(request.getDeadline());
        assignment.setMaximumMarks(request.getMaximumMarks());

        if (request.getStatus() != null) {
            assignment.setStatus(request.getStatus());
        } else {
            assignment.setStatus(AssignmentStatus.DRAFT);
        }

        Assignment saved = assignmentRepository.save(assignment);

        return assignmentMapper.toResponse(saved);
    }

    /*
     * Get assignment by ID
     */
    @Transactional(readOnly = true)
    public AssignmentResponse getAssignment(Long id) {

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Assignment not found with id: " + id));

        return assignmentMapper.toResponse(assignment);
    }

    /*
     * Get all assignments
     */
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAllAssignments() {

        return assignmentRepository.findAll()
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    /*
     * Update assignment
     */
    public AssignmentResponse updateAssignment(
            Long id,
            AssignmentRequest request,
            Course course,
            Batch batch,
            Trainer trainer) {

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Assignment not found with id: " + id));

        assignment.setTitle(request.getTitle());
        assignment.setDescription(request.getDescription());
        assignment.setCourse(course);
        assignment.setBatch(batch);
        assignment.setTrainer(trainer);
        assignment.setDifficulty(request.getDifficulty());
        assignment.setDeadline(request.getDeadline());
        assignment.setMaximumMarks(request.getMaximumMarks());

        if (request.getStatus() != null) {
            assignment.setStatus(request.getStatus());
        }

        Assignment updated =
                assignmentRepository.save(assignment);

        return assignmentMapper.toResponse(updated);
    }

    /*
     * Change assignment status
     */
    public AssignmentResponse updateStatus(
            Long id,
            AssignmentStatus status) {

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Assignment not found with id: " + id));

        assignment.setStatus(status);

        return assignmentMapper.toResponse(
                assignmentRepository.save(assignment));
    }

    /*
     * Delete assignment
     */
    public void deleteAssignment(Long id) {

        if (!assignmentRepository.existsById(id)) {
            throw new RuntimeException(
                    "Assignment not found with id: " + id);
        }

        assignmentRepository.deleteById(id);
    }
}