package com.skillsphere.examination.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ExamAttemptRequest {
	  @NotNull(message = "Exam ID is required")
	    @Positive(message = "Exam ID must be positive")
	    private Long examId;

	    /*
	     * Student belongs to another module.
	     * We only keep the foreign ID.
	     */
	    @NotNull(message = "Student ID is required")
	    @Positive(message = "Student ID must be positive")
	    private Long studentId;

	    public ExamAttemptRequest() {
	    }
}
