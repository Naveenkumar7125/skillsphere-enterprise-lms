package com.skillsphere.payment.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PaymentRequest {
    private Long studentId;
    private Long courseId;
    private Long feePlanId;
    private BigDecimal amount;
    private String paymentMethod;
    private String transactionReference;
    private LocalDate dueDate;
}
