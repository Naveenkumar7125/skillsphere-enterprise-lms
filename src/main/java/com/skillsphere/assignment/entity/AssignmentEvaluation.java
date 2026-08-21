package com.skillsphere.assignment.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.skillsphere.auth.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "assignment_evaluations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentEvaluation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "submission_id", nullable = false, unique = true)
	private AssignmentSubmission submission;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "evaluator_id", nullable = false)
	private User evaluator;
	@Column(precision = 8, scale = 2)
	private BigDecimal marks;
	@Column(columnDefinition = "TEXT")
	private String feedback;
	private LocalDateTime evaluatedAt;
}