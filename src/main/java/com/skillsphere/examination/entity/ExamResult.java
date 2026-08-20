package com.skillsphere.examination.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="exam_results")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ExamResult {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="attempt_id", nullable=false, unique=true) private ExamAttempt attempt;
    @Column(precision=8,scale=2) private BigDecimal totalMarks;
    @Column(precision=8,scale=2) private BigDecimal marksObtained;
    private Boolean passed;
    private LocalDateTime generatedAt;
}