package com.skillsphere.certificate.controller;

import com.skillsphere.certificate.dto.CertificateEligibilityResponse;
import com.skillsphere.certificate.dto.CertificateRequest;
import com.skillsphere.certificate.dto.CertificateResponse;
import com.skillsphere.certificate.service.CertificateService;
import com.skillsphere.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/certificates")
public class CertificateController {

    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @PostMapping("/generate")
    public ResponseEntity<ApiResponse<CertificateResponse>> generateCertificate(@Valid @RequestBody CertificateRequest request) {
        CertificateResponse response = certificateService.generateCertificate(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Certificate generated successfully", response));
    }

    @PostMapping("/check-eligibility")
    public ResponseEntity<ApiResponse<CertificateEligibilityResponse>> checkEligibility(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {
        CertificateEligibilityResponse response = certificateService.checkEligibility(studentId, courseId);
        return ResponseEntity.ok(ApiResponse.success("Eligibility checked successfully", response));
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<ApiResponse<List<CertificateResponse>>> getCertificatesByStudent(@PathVariable Long studentId) {
        List<CertificateResponse> response = certificateService.getCertificatesByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success("Certificates retrieved successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CertificateResponse>> getCertificateById(@PathVariable Long id) {
        CertificateResponse response = certificateService.getCertificateById(id);
        return ResponseEntity.ok(ApiResponse.success("Certificate retrieved successfully", response));
    }

    @GetMapping("/number/{certificateNumber}")
    public ResponseEntity<ApiResponse<CertificateResponse>> getCertificateByNumber(@PathVariable String certificateNumber) {
        CertificateResponse response = certificateService.getCertificateByNumber(certificateNumber);
        return ResponseEntity.ok(ApiResponse.success("Certificate retrieved successfully", response));
    }

    @PutMapping("/{id}/revoke")
    public ResponseEntity<ApiResponse<Void>> revokeCertificate(@PathVariable Long id) {
        certificateService.revokeCertificate(id);
        return ResponseEntity.ok(ApiResponse.success("Certificate revoked successfully"));
    }
}
