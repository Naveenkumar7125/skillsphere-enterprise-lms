package com.skillsphere.examination.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;


@Data
public class SubmitAnswerRequest {


    @NotNull(message = "Question ID is required")
    @Positive(message = "Question ID must be positive")
    private Long questionId;

    @NotNull(message = "Option ID is required")
    @Positive(message = "Option ID must be positive")
    private Long optionId;

    public SubmitAnswerRequest() {
    }
}
