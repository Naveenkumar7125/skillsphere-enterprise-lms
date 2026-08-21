package com.skillsphere.assignment.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillsphere.assignment.dto.AssignmentSubmissionRequest;
import com.skillsphere.assignment.dto.AssignmentSubmissionResponse;
import com.skillsphere.assignment.entity.Assignment;
import com.skillsphere.assignment.entity.AssignmentSubmission;
import com.skillsphere.assignment.enums.SubmissionStatus;
import com.skillsphere.assignment.mapper.AssignmentSubmissionMapper;
import com.skillsphere.assignment.repository.AssignmentRepository;
import com.skillsphere.assignment.repository.AssignmentSubmissionRepository;
import com.skillsphere.auth.entity.Student;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentSubmissionService {

    private final AssignmentSubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final AssignmentSubmissionMapper submissionMapper;

    /*
     * Submit assignment
     */
    public AssignmentSubmissionResponse submitAssignment(
            AssignmentSubmissionRequest request,
            Student student) {

        Assignment assignment =
                assignmentRepository.findById(
                        request.getAssignmentId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Assignment not found with id: "
                                        + request.getAssignmentId()));

        AssignmentSubmission submission =
                new AssignmentSubmission();

        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setVersion(request.getVersion());
        submission.setFilePath(request.getFilePath());

        LocalDateTime now = LocalDateTime.now();

        submission.setSubmittedAt(now);

        /*
         * Check deadline
         */
        if (assignment.getDeadline() != null
                && now.isAfter(assignment.getDeadline())) {

            submission.setStatus(SubmissionStatus.LATE);

        } else {

            submission.setStatus(SubmissionStatus.SUBMITTED);
        }

        AssignmentSubmission saved =
                submissionRepository.save(submission);

        return submissionMapper.toResponse(saved);
    }

    /*
     * Get submission by ID
     */
    @Transactional(readOnly = true)
    public AssignmentSubmissionResponse getSubmission(
            Long id) {

        AssignmentSubmission submission =
                submissionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Submission not found with id: "
                                        + id));

        return submissionMapper.toResponse(submission);
    }

    /*
     * Get all submissions for an assignment
     */
    @Transactional(readOnly = true)
    public List<AssignmentSubmissionResponse> getSubmissionsByAssignment(
            Assignment assignment) {

        return submissionRepository
                .findAll()
                .stream()
                .filter(submission ->
                        submission.getAssignment()
                                .getId()
                                .equals(assignment.getId()))
                .map(submissionMapper::toResponse)
                .toList();
    }

    /*
     * Get all submissions by a student
     */
    @Transactional(readOnly = true)
    public List<AssignmentSubmissionResponse> getSubmissionsByStudent(
            Student student) {

        return submissionRepository
                .findAll()
                .stream()
                .filter(submission ->
                        submission.getStudent()
                                .getId()
                                .equals(student.getId()))
                .map(submissionMapper::toResponse)
                .toList();
    }

    /*
     * Delete submission
     */
    public void deleteSubmission(Long id) {

        if (!submissionRepository.existsById(id)) {
            throw new RuntimeException(
                    "Submission not found with id: " + id);
        }

        submissionRepository.deleteById(id);
    }
}