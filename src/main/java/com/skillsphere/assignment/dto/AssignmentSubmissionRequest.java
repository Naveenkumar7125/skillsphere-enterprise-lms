package com.skillsphere.assignment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentSubmissionRequest {

    @NotNull
    private Long assignmentId;

    @NotNull
    private Long studentId;

    private Integer version;

    private String filePath;
}