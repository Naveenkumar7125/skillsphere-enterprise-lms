package com.skillsphere.examination.dto;

import java.time.LocalDateTime;

import com.skillsphere.examination.enums.ExamAttemptStatus;

import lombok.Data;

@Data
public class ExamAttemptResponse {
	
	  private Long id;

	    private Long examId;

	    private Long studentId;

	    private Integer attemptNumber;

	    private ExamAttemptStatus status;

	    private LocalDateTime startedAt;

	    private LocalDateTime submittedAt;

	    private LocalDateTime expiresAt;

	    private Integer remainingSeconds;

	    public ExamAttemptResponse() {
	    }


}
