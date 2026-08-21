package com.skillsphere.payment.dto;

import com.skillsphere.payment.enums.PaymentStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PaymentResponse {
    private Long id;
    private Long studentId;
    private Long courseId;
    private Long feePlanId;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String transactionReference;
    private PaymentStatus status;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
}
