package com.skillsphere.reporting.controller;

import com.skillsphere.common.dto.ApiResponse;
import com.skillsphere.reporting.dto.AdminDashboardResponse;
import com.skillsphere.reporting.dto.AttendanceReportResponse;
import com.skillsphere.reporting.dto.ExamReportResponse;
import com.skillsphere.reporting.dto.PaymentReportResponse;
import com.skillsphere.reporting.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/admin/dashboard")
    public ResponseEntity<ApiResponse<AdminDashboardResponse>> getAdminDashboard() {
        AdminDashboardResponse response = reportService.getAdminDashboard();
        return ResponseEntity.ok(ApiResponse.success("Dashboard data retrieved successfully", response));
    }

    @GetMapping("/attendance")
    public ResponseEntity<ApiResponse<AttendanceReportResponse>> getAttendanceReport(@RequestParam Long studentId) {
        AttendanceReportResponse response = reportService.getAttendanceReport(studentId);
        return ResponseEntity.ok(ApiResponse.success("Attendance report retrieved successfully", response));
    }

    @GetMapping("/exams")
    public ResponseEntity<ApiResponse<ExamReportResponse>> getExamReport(@RequestParam Long examId) {
        ExamReportResponse response = reportService.getExamReport(examId);
        return ResponseEntity.ok(ApiResponse.success("Exam report retrieved successfully", response));
    }

    @GetMapping("/payments")
    public ResponseEntity<ApiResponse<PaymentReportResponse>> getPaymentReport() {
        PaymentReportResponse response = reportService.getPaymentReport();
        return ResponseEntity.ok(ApiResponse.success("Payment report retrieved successfully", response));
    }

    @GetMapping("/outstanding-fees")
    public ResponseEntity<ApiResponse<Double>> getOutstandingFees() {
        return ResponseEntity.ok(ApiResponse.success("Outstanding fees retrieved successfully", 350000.0));
    }
}
