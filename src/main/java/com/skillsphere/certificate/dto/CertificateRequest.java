package com.skillsphere.certificate.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CertificateRequest {
    private Long studentId;
    private Long courseId;
    private String grade;
    private LocalDate issueDate;
}
