package com.skillsphere.examination.service;

import com.skillsphere.examination.dto.ExamAttemptRequest;
import com.skillsphere.examination.dto.ExamAttemptResponse;

public interface ExamAttemptService {
	 ExamAttemptResponse startAttempt(ExamAttemptRequest request);

	    ExamAttemptResponse getAttemptById(Long attemptId);

	    ExamAttemptResponse submitAttempt(Long attemptId);
}
