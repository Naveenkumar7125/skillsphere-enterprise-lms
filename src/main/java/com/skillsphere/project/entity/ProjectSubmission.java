package com.skillsphere.project.entity;

import java.time.LocalDateTime;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.project.enums.SubmissionStatus;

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
@Table(name="project_submissions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ProjectSubmission {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="project_id", nullable=false) private Project project;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="student_id", nullable=false) private Student student;
    @Column(name="git_repository_url",length=500) private String gitRepositoryUrl;
    @Column(columnDefinition="TEXT") private String submissionNotes;
    private LocalDateTime submittedAt;
    @Enumerated(EnumType.STRING) private SubmissionStatus status;
}