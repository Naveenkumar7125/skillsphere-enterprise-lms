package com.skillsphere.examination.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.skillsphere.batch.entity.Batch;
import com.skillsphere.course.entity.Course;
import com.skillsphere.examination.enums.ExamType;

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
@Table(name="exams")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Exam {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=200) private String title;
    @Column(columnDefinition="TEXT") private String description;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="course_id", nullable=false) private Course course;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="batch_id", nullable=false) private Batch batch;
    @Enumerated(EnumType.STRING) private ExamType type;
    private Integer durationMinutes;
    @Column(precision=8,scale=2) private BigDecimal maximumMarks;
    @Column(precision=8,scale=2) private BigDecimal negativeMarks;
    @Column(precision=8,scale=2) private BigDecimal passingMarks;
    private Integer attemptsAllowed;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    @Column(length=30) private String status;
}