package com.skillsphere.examination.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.examination.enums.ExamAttemptStatus;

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
@Table(name="exam_attempts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ExamAttempt {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="exam_id", nullable=false) private Exam exam;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="student_id", nullable=false) private Student student;
    private Integer attemptNumber;
    private LocalDateTime startedAt;
    private LocalDateTime submittedAt;
    @Enumerated(EnumType.STRING) private ExamAttemptStatus status;
    @Column(precision=8,scale=2) private BigDecimal score;
}