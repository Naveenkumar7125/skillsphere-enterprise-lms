package com.skillsphere.assignment.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentEvaluationRequest {

    @NotNull
    private Long submissionId;

    @NotNull
    private Long evaluatorId;

    @NotNull
    @PositiveOrZero
    private BigDecimal marks;

    private String feedback;
}