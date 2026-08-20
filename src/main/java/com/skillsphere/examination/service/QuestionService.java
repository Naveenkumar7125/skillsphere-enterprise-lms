package com.skillsphere.examination.service;

import java.util.List;

import com.skillsphere.examination.dto.CreateQuestionRequest;
import com.skillsphere.examination.dto.QuestionResponse;

public interface QuestionService {
	  QuestionResponse createQuestion(CreateQuestionRequest request);

	    QuestionResponse getQuestionById(Long questionId);

	    List<QuestionResponse> getQuestionsByExam(Long examId);

	    List<QuestionResponse> getAllQuestions();

	    QuestionResponse updateQuestion(Long questionId, CreateQuestionRequest request);

	    void deleteQuestion(Long questionId);

}
