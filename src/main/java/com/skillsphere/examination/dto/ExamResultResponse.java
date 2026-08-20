package com.skillsphere.examination.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ExamResultResponse {
	

    private Long id;

    private Long examId;

    private Long attemptId;

    private Long studentId;

    private BigDecimal totalMarks;

    private BigDecimal obtainedMarks;

    private BigDecimal passingMarks;

    private BigDecimal percentage;

    private Integer correctAnswers;

    private Integer wrongAnswers;

    private Integer unansweredQuestions;

    private Boolean passed;

    private LocalDateTime evaluatedAt;

    public ExamResultResponse() {
    }

}
