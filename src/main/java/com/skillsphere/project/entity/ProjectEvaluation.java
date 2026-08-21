package com.skillsphere.project.entity;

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
@Table(name="project_evaluations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ProjectEvaluation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="submission_id", nullable=false, unique=true) private ProjectSubmission submission;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="evaluator_id", nullable=false) private User evaluator;
    @Column(precision=6,scale=2) private BigDecimal architectureMarks;
    @Column(precision=6,scale=2) private BigDecimal codingStandardMarks;
    @Column(precision=6,scale=2) private BigDecimal databaseDesignMarks;
    @Column(precision=6,scale=2) private BigDecimal exceptionHandlingMarks;
    @Column(precision=6,scale=2) private BigDecimal securityMarks;
    @Column(precision=6,scale=2) private BigDecimal testingMarks;
    @Column(precision=6,scale=2) private BigDecimal uiUxMarks;
    @Column(precision=6,scale=2) private BigDecimal documentationMarks;
    @Column(precision=8,scale=2) private BigDecimal totalMarks;
    @Column(columnDefinition="TEXT") private String feedback;
    private LocalDateTime evaluatedAt;
}