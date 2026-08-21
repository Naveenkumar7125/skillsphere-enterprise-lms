package com.skillsphere.attendance.entity;

import java.time.LocalDateTime;

import com.skillsphere.attendance.enums.AttendanceStatus;
import com.skillsphere.auth.entity.Student;
import com.skillsphere.batch.entity.Session;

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
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="attendance",
       uniqueConstraints=@UniqueConstraint(name="uk_attendance_student_session", columnNames={"student_id","session_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Attendance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="session_id", nullable=false) private Session session;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="student_id", nullable=false) private Student student;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private AttendanceStatus status;
    private LocalDateTime markedAt;
}