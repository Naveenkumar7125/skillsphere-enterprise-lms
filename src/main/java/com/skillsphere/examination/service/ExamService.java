package com.skillsphere.examination.service;

import java.util.List;

import com.skillsphere.examination.dto.CreateExamRequest;
import com.skillsphere.examination.dto.ExamResponse;

public interface ExamService  {
	 ExamResponse createExam(CreateExamRequest request);

	    ExamResponse getExamById(Long examId);

	    List<ExamResponse> getAllExams();

	    ExamResponse updateExam(Long examId, CreateExamRequest request);

	    void deleteExam(Long examId);

}
