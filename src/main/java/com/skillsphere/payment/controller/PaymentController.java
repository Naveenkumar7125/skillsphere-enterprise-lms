package com.skillsphere.payment.controller;

import com.skillsphere.common.dto.ApiResponse;
import com.skillsphere.payment.dto.FeePlanRequest;
import com.skillsphere.payment.dto.FeePlanResponse;
import com.skillsphere.payment.dto.PaymentRequest;
import com.skillsphere.payment.dto.PaymentResponse;
import com.skillsphere.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/fee-plans")
    public ResponseEntity<ApiResponse<FeePlanResponse>> createFeePlan(@Valid @RequestBody FeePlanRequest request) {
        FeePlanResponse response = paymentService.createFeePlan(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Fee plan created successfully", response));
    }

    @GetMapping("/fee-plans")
    public ResponseEntity<ApiResponse<List<FeePlanResponse>>> getAllFeePlans() {
        List<FeePlanResponse> response = paymentService.getAllFeePlans();
        return ResponseEntity.ok(ApiResponse.success("Fee plans retrieved successfully", response));
    }

    @GetMapping("/fee-plans/{id}")
    public ResponseEntity<ApiResponse<FeePlanResponse>> getFeePlanById(@PathVariable Long id) {
        FeePlanResponse response = paymentService.getFeePlanById(id);
        return ResponseEntity.ok(ApiResponse.success("Fee plan retrieved successfully", response));
    }

    @GetMapping("/courses/{courseId}/fee-plans")
    public ResponseEntity<ApiResponse<List<FeePlanResponse>>> getFeePlansByCourse(@PathVariable Long courseId) {
        List<FeePlanResponse> response = paymentService.getFeePlansByCourse(courseId);
        return ResponseEntity.ok(ApiResponse.success("Fee plans retrieved successfully", response));
    }

    @PostMapping("/payments")
    public ResponseEntity<ApiResponse<PaymentResponse>> createPayment(@Valid @RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.createPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Payment created successfully", response));
    }

    @PutMapping("/payments/{id}/process")
    public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(@PathVariable Long id) {
        PaymentResponse response = paymentService.processPayment(id);
        return ResponseEntity.ok(ApiResponse.success("Payment processed successfully", response));
    }

    @PutMapping("/payments/{id}/cancel")
    public ResponseEntity<ApiResponse<PaymentResponse>> cancelPayment(@PathVariable Long id) {
        PaymentResponse response = paymentService.cancelPayment(id);
        return ResponseEntity.ok(ApiResponse.success("Payment cancelled successfully", response));
    }

    @GetMapping("/students/{studentId}/payments")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getStudentPayments(@PathVariable Long studentId) {
        List<PaymentResponse> response = paymentService.getPaymentsByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success("Student payments retrieved successfully", response));
    }

    @GetMapping("/students/{studentId}/payments/total")
    public ResponseEntity<ApiResponse<BigDecimal>> getTotalPaidByStudent(@PathVariable Long studentId) {
        BigDecimal total = paymentService.getTotalPaidByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success("Total paid retrieved successfully", total));
    }

    @GetMapping("/students/{studentId}/fees/outstanding")
    public ResponseEntity<ApiResponse<BigDecimal>> getOutstandingFees(@PathVariable Long studentId) {
        BigDecimal outstanding = paymentService.getOutstandingFees(studentId);
        return ResponseEntity.ok(ApiResponse.success("Outstanding fees retrieved successfully", outstanding));
    }

    @GetMapping("/reports/revenue")
    public ResponseEntity<ApiResponse<BigDecimal>> getTotalRevenue() {
        BigDecimal revenue = paymentService.getTotalRevenue();
        return ResponseEntity.ok(ApiResponse.success("Total revenue retrieved successfully", revenue));
    }
}
