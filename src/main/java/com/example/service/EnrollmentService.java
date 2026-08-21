package com.example.service;

import com.example.entity.Course;
import com.example.entity.Enrollment;
import com.example.entity.User;
import com.example.repository.CourseRepository;
import com.example.repository.EnrollmentRepository;
import com.example.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            UserRepository userRepository,
            CourseRepository courseRepository) {

        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    // Student Enrollment
    public Enrollment enrollStudent(
            Long studentId,
            Long courseId) {

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student not found with id: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found with id: " + courseId));

        // Prevent duplicate enrollment
        if (enrollmentRepository.existsByStudentAndCourse(
                student, course)) {

            throw new RuntimeException(
                    "Student is already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(LocalDateTime.now());
        enrollment.setStatus("ACTIVE");

        return enrollmentRepository.save(enrollment);
    }

    // Get Enrollment by ID
    public Enrollment getEnrollmentById(Long id) {

        return enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Enrollment not found with id: " + id));
    }

    // Get All Enrollments
    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository.findAll();
    }

    // Get Enrollments of a Student
    public List<Enrollment> getEnrollmentsByStudent(
            Long studentId) {

        return enrollmentRepository.findByStudentId(studentId);
    }

    // Get Students Enrolled in a Course
    public List<Enrollment> getEnrollmentsByCourse(
            Long courseId) {

        return enrollmentRepository.findByCourseId(courseId);
    }

    // Check Enrollment
    public boolean isStudentEnrolled(
            Long studentId,
            Long courseId) {

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student not found with id: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found with id: " + courseId));

        return enrollmentRepository
                .existsByStudentAndCourse(student, course);
    }

    // Update Enrollment Status
    public Enrollment updateStatus(
            Long enrollmentId,
            String status) {

        Enrollment enrollment =
                getEnrollmentById(enrollmentId);

        enrollment.setStatus(status);

        return enrollmentRepository.save(enrollment);
    }

    // Delete / Cancel Enrollment
    public void cancelEnrollment(Long enrollmentId) {

        Enrollment enrollment =
                getEnrollmentById(enrollmentId);

        enrollment.setStatus("CANCELLED");

        enrollmentRepository.save(enrollment);
    }
}