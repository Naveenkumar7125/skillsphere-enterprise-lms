package com.skillsphere.reporting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class ExamReportResponse {
    private Long examId;
    private String examTitle;
    private Long batchId;
    private String batchCode;
    private long totalStudents;
    private long attemptedStudents;
    private long passedStudents;
    private double passPercentage;
    private BigDecimal averageScore;
    private BigDecimal highestScore;
    private BigDecimal lowestScore;
    private Map<String, Object> scoreDistribution;
}
