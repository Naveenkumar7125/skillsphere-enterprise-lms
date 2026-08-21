package com.skillsphere.assignment.dto;

import java.time.LocalDateTime;

import com.skillsphere.assignment.enums.AssignmentStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Long courseId;

    @NotNull
    private Long batchId;

    @NotNull
    private Long trainerId;

    private String difficulty;

    @NotNull
    private LocalDateTime deadline;

    @NotNull
    @Positive
    private Integer maximumMarks;

    private AssignmentStatus status;
}