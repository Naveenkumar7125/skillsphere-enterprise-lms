package com.skillsphere.examination.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.skillsphere.examination.enums.ExamType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class CreateExamRequest {

	
	

	    @NotBlank(message = "Exam title is required")
	    @Size(max = 200, message = "Exam title must not exceed 200 characters")
	    private String title;

	    @Size(max = 1000, message = "Description must not exceed 1000 characters")
	    private String description;

	    @NotNull(message = "Exam type is required")
	    private ExamType examType;

	    /*
	     * References to entities owned by other modules.
	     * No Course/Batch entity is created here.
	     */
	    @NotNull(message = "Course ID is required")
	    @Positive(message = "Course ID must be positive")
	    private Long courseId;

	    @NotNull(message = "Batch ID is required")
	    @Positive(message = "Batch ID must be positive")
	    private Long batchId;

	    @NotNull(message = "Start time is required")
	    private LocalDateTime startTime;

	    @NotNull(message = "End time is required")
	    private LocalDateTime endTime;

	    @NotNull(message = "Duration is required")
	    @Positive(message = "Duration must be positive")
	    private Integer durationMinutes;

	    @NotNull(message = "Allowed attempts is required")
	    @Positive(message = "Allowed attempts must be positive")
	    private Integer allowedAttempts;

	    @NotNull(message = "Total marks is required")
	    @PositiveOrZero(message = "Total marks cannot be negative")
	    private BigDecimal totalMarks;

	    @NotNull(message = "Passing marks is required")
	    @PositiveOrZero(message = "Passing marks cannot be negative")
	    private BigDecimal passingMarks;

	    @NotNull(message = "Positive mark is required")
	    @PositiveOrZero(message = "Positive mark cannot be negative")
	    private BigDecimal positiveMark;

	    @NotNull(message = "Negative mark is required")
	    @PositiveOrZero(message = "Negative mark cannot be negative")
	    private BigDecimal negativeMark;

	    public CreateExamRequest() {
	    }

	}
