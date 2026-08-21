package com.skillsphere.certificate.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CertificateResponse {
    private Long id;
    private String certificateNumber;
    private Long studentId;
    private Long courseId;
    private LocalDate issueDate;
    private String grade;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
