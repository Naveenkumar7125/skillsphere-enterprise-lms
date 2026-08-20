package com.skillsphere.examination.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OptionRequest {

	
	 @NotBlank(message = "Option text is required")
	    private String optionText;

	    @NotNull(message = "Correct answer flag is required")
	    private Boolean isCorrect;
}
