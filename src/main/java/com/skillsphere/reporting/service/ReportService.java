package com.skillsphere.reporting.service;

import com.skillsphere.reporting.dto.AdminDashboardResponse;
import com.skillsphere.reporting.dto.AttendanceReportResponse;
import com.skillsphere.reporting.dto.ExamReportResponse;
import com.skillsphere.reporting.dto.PaymentReportResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportService {

    public AdminDashboardResponse getAdminDashboard() {
        AdminDashboardResponse response = new AdminDashboardResponse();
        response.setTotalStudents(150);
        response.setTotalTrainers(25);
        response.setTotalCourses(30);
        response.setActiveCourses(20);
        response.setTotalBatches(15);
        response.setActiveBatches(10);
        response.setCompletedBatches(5);
        response.setTodaySessions(8);
        response.setPendingAssignments(45);
        response.setUpcomingExams(12);
        response.setAverageAttendance(82.5);
        response.setAverageExamScore(78.3);
        response.setTotalRevenue(new BigDecimal("2500000"));
        response.setPendingFees(new BigDecimal("350000"));

        Map<String, Object> activities = new HashMap<>();
        activities.put("recentRegistrations", 12);
        activities.put("recentPayments", 8);
        activities.put("recentCertificates", 5);
        response.setRecentActivities(activities);

        return response;
    }

    public AttendanceReportResponse getAttendanceReport(Long studentId) {
        AttendanceReportResponse response = new AttendanceReportResponse();
        response.setStudentId(studentId);
        response.setStudentName("Student Name");
        response.setBatchId(1L);
        response.setBatchCode("BATCH-001");
        response.setTotalSessions(40);
        response.setPresentSessions(32);
        response.setAbsentSessions(6);
        response.setLateSessions(2);
        response.setAttendancePercentage(80.0);

        Map<String, Double> monthly = new HashMap<>();
        monthly.put("Jan", 85.0);
        monthly.put("Feb", 78.0);
        monthly.put("Mar", 82.0);
        response.setMonthlyAttendance(monthly);

        return response;
    }

    public ExamReportResponse getExamReport(Long examId) {
        ExamReportResponse response = new ExamReportResponse();
        response.setExamId(examId);
        response.setExamTitle("Java Final Exam");
        response.setBatchId(1L);
        response.setBatchCode("BATCH-001");
        response.setTotalStudents(30);
        response.setAttemptedStudents(28);
        response.setPassedStudents(22);
        response.setPassPercentage(78.57);
        response.setAverageScore(new BigDecimal("72.5"));
        response.setHighestScore(new BigDecimal("95.0"));
        response.setLowestScore(new BigDecimal("35.0"));

        Map<String, Object> distribution = new HashMap<>();
        distribution.put("0-40", 3);
        distribution.put("41-60", 5);
        distribution.put("61-80", 12);
        distribution.put("81-100", 8);
        response.setScoreDistribution(distribution);

        return response;
    }

    public PaymentReportResponse getPaymentReport() {
        PaymentReportResponse response = new PaymentReportResponse();
        response.setTotalRevenue(new BigDecimal("2500000"));
        response.setTotalPending(new BigDecimal("350000"));
        response.setTotalPaid(new BigDecimal("2150000"));
        response.setTotalPayments(450);
        response.setPendingPayments(35);
        response.setPaidPayments(415);

        Map<String, BigDecimal> monthlyRevenue = new HashMap<>();
        monthlyRevenue.put("Jan", new BigDecimal("200000"));
        monthlyRevenue.put("Feb", new BigDecimal("250000"));
        monthlyRevenue.put("Mar", new BigDecimal("300000"));
        response.setRevenueByMonth(monthlyRevenue);

        Map<String, Long> methodCount = new HashMap<>();
        methodCount.put("Credit Card", 180L);
        methodCount.put("Debit Card", 120L);
        methodCount.put("UPI", 150L);
        response.setPaymentsByMethod(methodCount);

        return response;
    }
}
