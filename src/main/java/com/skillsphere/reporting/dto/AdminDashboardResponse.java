package com.skillsphere.reporting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class AdminDashboardResponse {
    private long totalStudents;
    private long totalTrainers;
    private long totalCourses;
    private long activeCourses;
    private long totalBatches;
    private long activeBatches;
    private long completedBatches;
    private long todaySessions;
    private long pendingAssignments;
    private long upcomingExams;
    private double averageAttendance;
    private double averageExamScore;
    private BigDecimal totalRevenue;
    private BigDecimal pendingFees;
    private Map<String, Object> recentActivities;
}
