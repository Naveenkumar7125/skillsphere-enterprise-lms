package com.skillsphere.reporting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class PaymentReportResponse {
    private BigDecimal totalRevenue;
    private BigDecimal totalPending;
    private BigDecimal totalPaid;
    private long totalPayments;
    private long pendingPayments;
    private long paidPayments;
    private Map<String, BigDecimal> revenueByMonth;
    private Map<String, Long> paymentsByMethod;
}
