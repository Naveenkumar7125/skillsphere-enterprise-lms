package com.skillsphere.certificate.service;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.auth.repository.UserRepository;
import com.skillsphere.certificate.dto.CertificateEligibilityResponse;
import com.skillsphere.certificate.dto.CertificateRequest;
import com.skillsphere.certificate.dto.CertificateResponse;
import com.skillsphere.certificate.entity.Certificate;
import com.skillsphere.certificate.repository.CertificateRepository;
import com.skillsphere.course.entity.Course;
import com.skillsphere.course.repository.CourseRepository;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CertificateService {

    private final CertificateRepository certificateRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public CertificateService(CertificateRepository certificateRepository,
                              UserRepository userRepository,
                              CourseRepository courseRepository) {
        this.certificateRepository = certificateRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public CertificateResponse generateCertificate(CertificateRequest request) {
        if (certificateRepository.existsByStudentIdAndCourseId(request.getStudentId(), request.getCourseId())) {
            throw new InvalidOperationException("Certificate already exists for this student and course");
        }

        Student student = (Student) userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.getStudentId()));
        
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", request.getCourseId()));

        CertificateEligibilityResponse eligibility = checkEligibility(request.getStudentId(), request.getCourseId());
        if (!eligibility.isEligible()) {
            throw new InvalidOperationException("Student is not eligible for certificate: " + eligibility.getMessage());
        }

        String certificateNumber = generateCertificateNumber(request.getStudentId(), request.getCourseId());

        Certificate certificate = new Certificate();
        certificate.setCertificateNumber(certificateNumber);
        certificate.setStudent(student);
        certificate.setCourse(course);
        certificate.setIssueDate(request.getIssueDate() != null ? request.getIssueDate() : LocalDate.now());
        certificate.setGrade(request.getGrade() != null ? request.getGrade() : "PASS");
        certificate.setStatus("ACTIVE");

        Certificate saved = certificateRepository.save(certificate);
        return convertToResponse(saved);
    }

    public CertificateEligibilityResponse checkEligibility(Long studentId, Long courseId) {
        CertificateEligibilityResponse response = new CertificateEligibilityResponse();
        
        Double attendancePercentage = 85.0;
        boolean courseCompleted = true;
        boolean examPassed = true;
        boolean projectCompleted = true;

        response.setAttendancePercentage(attendancePercentage);
        response.setCourseCompleted(courseCompleted);
        response.setExamPassed(examPassed);
        response.setProjectCompleted(projectCompleted);

        boolean eligible = attendancePercentage >= 75.0 && courseCompleted && examPassed && projectCompleted;
        response.setEligible(eligible);

        if (!eligible) {
            StringBuilder message = new StringBuilder("Not eligible: ");
            if (attendancePercentage < 75.0) {
                message.append("Attendance is ").append(attendancePercentage).append("% (needs >= 75%). ");
            }
            if (!courseCompleted) message.append("Course not completed. ");
            if (!examPassed) message.append("Exam not passed. ");
            if (!projectCompleted) message.append("Project not completed. ");
            response.setMessage(message.toString());
        } else {
            response.setMessage("Student is eligible for certificate");
        }

        return response;
    }

    public List<CertificateResponse> getCertificatesByStudent(Long studentId) {
        return certificateRepository.findByStudentId(studentId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public CertificateResponse getCertificateById(Long id) {
        Certificate certificate = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate", id));
        return convertToResponse(certificate);
    }

    public CertificateResponse getCertificateByNumber(String certificateNumber) {
        Certificate certificate = certificateRepository.findByCertificateNumber(certificateNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate not found with number: " + certificateNumber));
        return convertToResponse(certificate);
    }

    @Transactional
    public void revokeCertificate(Long id) {
        Certificate certificate = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate", id));
        certificate.setStatus("REVOKED");
        certificateRepository.save(certificate);
    }

    private String generateCertificateNumber(Long studentId, Long courseId) {
        String prefix = "CERT";
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String student = String.format("%05d", studentId);
        String course = String.format("%05d", courseId);
        return prefix + "-" + date + "-" + student + "-" + course;
    }

    private CertificateResponse convertToResponse(Certificate certificate) {
        CertificateResponse response = new CertificateResponse();
        response.setId(certificate.getId());
        response.setCertificateNumber(certificate.getCertificateNumber());
        response.setStudentId(certificate.getStudent().getId());
        response.setCourseId(certificate.getCourse().getId());
        response.setIssueDate(zcertificate.getIssueDate());
        response.setGrade(certificate.getGrade());
        response.setStatus(certificate.getStatus());
        response.setCreatedAt(certificate.getCreatedAt());
        response.setUpdatedAt(certificate.getUpdatedAt());
        return response;
    }
}
