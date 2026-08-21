package com.skillsphere.payment.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class FeePlanRequest {
    private Long courseId;
    private String name;
    private BigDecimal totalAmount;
    private Integer numberOfInstallments;
    private String description;
}
