package com.skillsphere.examination.service;

import com.skillsphere.examination.dto.SubmitAnswerRequest;

public interface AnswerService {
	
	void submitAnswer(Long attemptId, SubmitAnswerRequest request);

}
