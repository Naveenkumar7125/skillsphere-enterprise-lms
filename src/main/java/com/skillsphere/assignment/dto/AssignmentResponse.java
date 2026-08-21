 package com.skillsphere.assignment.dto;

import java.time.LocalDateTime;

import com.skillsphere.assignment.enums.AssignmentStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentResponse {

    private Long id;

    private String title;

    private String description;

    private Long courseId;

    private Long batchId;

    private Long trainerId;

    private String difficulty;

    private LocalDateTime deadline;

    private Integer maximumMarks;

    private AssignmentStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}