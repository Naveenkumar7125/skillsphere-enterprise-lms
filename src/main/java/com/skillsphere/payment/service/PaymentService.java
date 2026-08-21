package com.skillsphere.payment.service;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.auth.repository.StudentRepository;
import com.skillsphere.auth.repository.UserRepository;
import com.skillsphere.course.entity.Course;
import com.skillsphere.course.repository.CourseRepository;
import com.skillsphere.exception.ResourceNotFoundException;
import com.skillsphere.payment.dto.FeePlanRequest;
import com.skillsphere.payment.dto.FeePlanResponse;
import com.skillsphere.payment.dto.PaymentRequest;
import com.skillsphere.payment.dto.PaymentResponse;
import com.skillsphere.payment.entity.FeePlan;
import com.skillsphere.payment.entity.Payment;
import com.skillsphere.payment.enums.PaymentStatus;
import com.skillsphere.payment.repository.FeePlanRepository;
import com.skillsphere.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final FeePlanRepository feePlanRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public PaymentService(PaymentRepository paymentRepository, 
                          FeePlanRepository feePlanRepository,
                          CourseRepository courseRepository,
                          StudentRepository studentRepository,
                          UserRepository userRepository) {
        this.paymentRepository = paymentRepository;
        this.feePlanRepository = feePlanRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public FeePlanResponse createFeePlan(FeePlanRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", request.getCourseId()));

        FeePlan feePlan = new FeePlan();
        feePlan.setCourse(course);
        feePlan.setName(request.getName());
        feePlan.setTotalAmount(request.getTotalAmount());
        feePlan.setNumberOfInstallments(request.getNumberOfInstallments());
        feePlan.setDescription(request.getDescription());

        FeePlan saved = feePlanRepository.save(feePlan);
        return convertToFeePlanResponse(saved);
    }

    public List<FeePlanResponse> getAllFeePlans() {
        return feePlanRepository.findAll().stream()
                .map(this::convertToFeePlanResponse)
                .collect(Collectors.toList());
    }

    public List<FeePlanResponse> getFeePlansByCourse(Long courseId) {
        return feePlanRepository.findByCourseId(courseId).stream()
                .map(this::convertToFeePlanResponse)
                .collect(Collectors.toList());
    }

    public FeePlanResponse getFeePlanById(Long id) {
        FeePlan feePlan = feePlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FeePlan", id));
        return convertToFeePlanResponse(feePlan);
    }

    @Transactional
    public PaymentResponse createPayment(PaymentRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.getStudentId()));
        
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", request.getCourseId()));

        FeePlan feePlan = null;
        if (request.getFeePlanId() != null) {
            feePlan = feePlanRepository.findById(request.getFeePlanId())
                    .orElse(null);
        }

        Payment payment = new Payment();
        payment.setStudent(student);
        payment.setCourse(course);
        payment.setFeePlan(feePlan);
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setTransactionReference(request.getTransactionReference());
        payment.setDueDate(request.getDueDate());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setCreatedAt(LocalDateTime.now());

        Payment saved = paymentRepository.save(payment);
        return convertToPaymentResponse(saved); // ← This calls the helper method
    }

    @Transactional
    public PaymentResponse processPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", paymentId));

        payment.setStatus(PaymentStatus.PAID);
        payment.setPaymentDate(LocalDate.now());

        Payment saved = paymentRepository.save(payment);
        return convertToPaymentResponse(saved); // ← This calls the helper method
    }

    @Transactional
    public PaymentResponse cancelPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", paymentId));

        payment.setStatus(PaymentStatus.CANCELLED);
        Payment saved = paymentRepository.save(payment);
        return convertToPaymentResponse(saved); // ← This calls the helper method
    }

    public List<PaymentResponse> getPaymentsByStudent(Long studentId) {
        return paymentRepository.findByStudentId(studentId).stream()
                .map(this::convertToPaymentResponse) // ← This calls the helper method
                .collect(Collectors.toList());
    }

    public BigDecimal getTotalPaidByStudent(Long studentId) {
        BigDecimal total = paymentRepository.getTotalPaidByStudent(studentId);
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal getTotalRevenue() {
        BigDecimal revenue = paymentRepository.getTotalRevenue();
        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    public BigDecimal getOutstandingFees(Long studentId) {
        return BigDecimal.ZERO;
    }

    // ========== HELPER METHODS (Private) ==========
    
    /**
     * Converts a Payment entity to a PaymentResponse DTO
     */
    private PaymentResponse convertToPaymentResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setStudentId(payment.getStudent().getId());
        response.setCourseId(payment.getCourse().getId());
        response.setFeePlanId(payment.getFeePlan() != null ? payment.getFeePlan().getId() : null);
        response.setAmount(payment.getAmount());
        response.setPaymentDate(payment.getPaymentDate());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setTransactionReference(payment.getTransactionReference());
        response.setStatus(payment.getStatus());
        response.setDueDate(payment.getDueDate());
        response.setCreatedAt(payment.getCreatedAt());
        return response;
    }

    /**
     * Converts a FeePlan entity to a FeePlanResponse DTO
     */
    private FeePlanResponse convertToFeePlanResponse(FeePlan feePlan) {
        FeePlanResponse response = new FeePlanResponse();
        response.setId(feePlan.getId());
        response.setCourseId(feePlan.getCourse().getId());
        response.setName(feePlan.getName());
        response.setTotalAmount(feePlan.getTotalAmount());
        response.setNumberOfInstallments(feePlan.getNumberOfInstallments());
        response.setDescription(feePlan.getDescription());
        response.setCreatedAt(feePlan.getCreatedAt());
        response.setUpdatedAt(feePlan.getUpdatedAt());
        return response;
    }
}