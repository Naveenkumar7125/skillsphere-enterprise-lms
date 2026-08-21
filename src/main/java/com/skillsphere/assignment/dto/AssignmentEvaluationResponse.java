package com.skillsphere.assignment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentEvaluationResponse {

    private Long id;

    private Long submissionId;

    private Long evaluatorId;

    private BigDecimal marks;

    private String feedback;

    private LocalDateTime evaluatedAt;
}