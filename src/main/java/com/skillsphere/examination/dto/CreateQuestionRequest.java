package com.skillsphere.examination.dto;



import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class CreateQuestionRequest {
	
	 @NotNull(message = "Exam ID is required")
	    @Positive(message = "Exam ID must be positive")
	    private Long examId;

	    @NotBlank(message = "Question text is required")
	    private String questionText;

	    @NotNull(message = "Marks are required")
	    @Positive(message = "Marks must be positive")
	    private BigDecimal marks;

	    @NotNull(message = "Negative marks are required")
	    @PositiveOrZero(message = "Negative marks cannot be negative")
	    private BigDecimal negativeMarks;

	    @NotEmpty(message = "At least two options are required")
	    @Size(min = 2, message = "At least two options are required")
	    @Valid
	    private List<OptionRequest> options;

	    public CreateQuestionRequest() {
	    }

}
