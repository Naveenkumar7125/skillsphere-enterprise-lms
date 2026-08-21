package com.skillsphere.attendance.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillsphere.attendance.dto.AttendancePercentageResponse;
import com.skillsphere.attendance.dto.AttendanceResponse;
import com.skillsphere.attendance.dto.AttendanceRequest;
import com.skillsphere.attendance.entity.Attendance;
import com.skillsphere.attendance.enums.AttendanceStatus;
import com.skillsphere.attendance.mapper.AttendanceMapper;
import com.skillsphere.attendance.repository.AttendanceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;

    /*
     * Get attendance by ID
     */
    @Transactional(readOnly = true)
    public AttendanceResponse getAttendance(Long id) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Attendance not found with id: " + id));

        return attendanceMapper.toResponse(attendance);
    }

    /*
     * Get all attendance records
     */
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAllAttendance() {

        return attendanceRepository.findAll()
                .stream()
                .map(attendanceMapper::toResponse)
                .toList();
    }

    /*
     * Delete attendance record
     */
    public void deleteAttendance(Long id) {

        if (!attendanceRepository.existsById(id)) {
            throw new RuntimeException(
                    "Attendance not found with id: " + id);
        }

        attendanceRepository.deleteById(id);
    }

    /*
     * Calculate attendance percentage.
     *
     * This method will be completed with the
     * StudentRepository and SessionRepository
     * integration.
     */
    @Transactional(readOnly = true)
    public AttendancePercentageResponse
    getAttendancePercentage(Long studentId) {

        List<Attendance> records =
                attendanceRepository.findAll()
                        .stream()
                        .filter(attendance ->
                                attendance.getStudent()
                                        .getId()
                                        .equals(studentId))
                        .toList();

        long totalSessions = records.size();

        long presentSessions = records.stream()
                .filter(attendance ->
                        attendance.getStatus()
                                == AttendanceStatus.PRESENT)
                .count();

        double percentage = totalSessions == 0
                ? 0.0
                : (presentSessions * 100.0) / totalSessions;

        return new AttendancePercentageResponse(
                studentId,
                totalSessions,
                presentSessions,
                percentage
        );
    }
}