package com.skillsphere.attendance.dto;

import java.time.LocalDateTime;

import com.skillsphere.attendance.enums.AttendanceStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceResponse {

    private Long id;

    private Long sessionId;

    private Long studentId;

    private AttendanceStatus status;

    private LocalDateTime markedAt;
}