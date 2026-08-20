package com.skillsphere.examination.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name="exam_questions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Question {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="exam_id", nullable=false) private Exam exam;
    @Column(name="question_text", nullable=false, columnDefinition="TEXT") private String questionText;
    @Column(name="question_type",length=30) private String questionType;
    @Column(precision=8,scale=2) private BigDecimal marks;
    @Column(precision=8,scale=2) private BigDecimal negativeMarks;
    @Column(name="order_number") private Integer orderNumber;
}