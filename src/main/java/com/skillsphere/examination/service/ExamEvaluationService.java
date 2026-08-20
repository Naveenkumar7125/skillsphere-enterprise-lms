package com.skillsphere.examination.service;

import com.skillsphere.examination.dto.ExamResultResponse;

public interface ExamEvaluationService {
	
    ExamResultResponse evaluateAttempt(Long attemptId);

}
