package com.skillsphere.examination.service;

import com.skillsphere.examination.dto.ExamResultResponse;

public interface ExamResultService {

    ExamResultResponse getResultByAttemptId(Long attemptId);
}