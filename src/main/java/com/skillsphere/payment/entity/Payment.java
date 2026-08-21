package com.skillsphere.payment.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.course.entity.Course;
import com.skillsphere.payment.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "student_id", nullable = false)
	private Student student;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "course_id", nullable = false)
	private Course course;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fee_plan_id")
	private FeePlan feePlan;
	
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal amount;
	
	private LocalDate paymentDate;
	
	@Column(length = 30)
	private String paymentMethod;
	
	@Column(length = 150)
	private String transactionReference;
	
	@Enumerated(EnumType.STRING)
	private PaymentStatus status;
	
	private LocalDate dueDate;
	
	private LocalDateTime createdAt;
}
