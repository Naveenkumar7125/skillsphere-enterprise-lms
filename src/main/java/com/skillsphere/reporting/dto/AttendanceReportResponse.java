package com.skillsphere.reporting.dto;

import lombok.Data;
import java.util.Map;

@Data
public class AttendanceReportResponse {
    private Long studentId;
    private String studentName;
    private Long batchId;
    private String batchCode;
    private long totalSessions;
    private long presentSessions;
    private long absentSessions;
    private long lateSessions;
    private double attendancePercentage;
    private Map<String, Double> monthlyAttendance;
}
