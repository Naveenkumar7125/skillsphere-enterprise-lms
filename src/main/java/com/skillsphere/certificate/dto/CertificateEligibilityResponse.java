package com.skillsphere.certificate.dto;

import lombok.Data;

@Data
public class CertificateEligibilityResponse {
    private boolean eligible;
    private String message;
    private Double attendancePercentage;
    private boolean courseCompleted;
    private boolean examPassed;
    private boolean projectCompleted;
}
