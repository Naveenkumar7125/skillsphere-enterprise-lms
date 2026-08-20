package com.skillsphere.examination.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.skillsphere.examination.enums.ExamType;

import lombok.Data;


@Data
public class ExamResponse {
	

    private Long id;

    private String title;

    private String description;

    private ExamType examType;

    private Long courseId;

    private Long batchId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer durationMinutes;

    private Integer allowedAttempts;

    private BigDecimal totalMarks;

    private BigDecimal passingMarks;

    private BigDecimal positiveMark;

    private BigDecimal negativeMark;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public ExamResponse() {
    }

}
