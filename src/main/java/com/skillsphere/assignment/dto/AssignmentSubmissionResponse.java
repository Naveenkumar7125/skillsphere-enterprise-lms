package com.skillsphere.assignment.dto;

import java.time.LocalDateTime;

import com.skillsphere.assignment.enums.SubmissionStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentSubmissionResponse {

    private Long id;

    private Long assignmentId;

    private Long studentId;

    private Integer version;

    private String filePath;

    private LocalDateTime submittedAt;

    private SubmissionStatus status;
}