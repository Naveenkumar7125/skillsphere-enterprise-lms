package com.skillsphere.attendance.mapper;

import org.springframework.stereotype.Component;

import com.skillsphere.attendance.dto.AttendanceResponse;
import com.skillsphere.attendance.entity.Attendance;

@Component
public class AttendanceMapper {

    public AttendanceResponse toResponse(Attendance attendance) {

        AttendanceResponse response = new AttendanceResponse();

        response.setId(attendance.getId());

        if (attendance.getSession() != null) {
            response.setSessionId(
                    attendance.getSession().getId());
        }

        if (attendance.getStudent() != null) {
            response.setStudentId(
                    attendance.getStudent().getId());
        }

        response.setStatus(attendance.getStatus());
        response.setMarkedAt(attendance.getMarkedAt());

        return response;
    }
} 