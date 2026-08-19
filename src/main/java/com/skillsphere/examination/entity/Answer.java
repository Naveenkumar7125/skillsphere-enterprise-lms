package com.skillsphere.examination.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name="answers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Answer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="attempt_id", nullable=false) private ExamAttempt attempt;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="question_id", nullable=false) private Question question;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="selected_option_id") private Option selectedOption;
    @Column(columnDefinition="TEXT") private String textAnswer;
    @Column(columnDefinition="LONGTEXT") private String codingAnswer;
    @Column(precision=8,scale=2) private BigDecimal marksAwarded;
}