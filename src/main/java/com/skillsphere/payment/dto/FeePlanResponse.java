package com.skillsphere.payment.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FeePlanResponse {
    private Long id;
    private Long courseId;
    private String name;
    private BigDecimal totalAmount;
    private Integer numberOfInstallments;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
