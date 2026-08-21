package com.skillsphere.attendance.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AttendancePercentageResponse {

    private Long studentId;

    private long totalSessions;

    private long presentSessions;

    private double attendancePercentage;
}