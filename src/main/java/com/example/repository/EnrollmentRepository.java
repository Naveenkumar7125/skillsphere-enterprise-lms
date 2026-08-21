package com.example.repository;

import com.example.entity.Course;
import com.example.entity.Enrollment;
import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudent(User student);

    List<Enrollment> findByCourse(Course course);

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    Optional<Enrollment> findByStudentAndCourse(
            User student,
            Course course
    );

    boolean existsByStudentAndCourse(
            User student,
            Course course
    );

    List<Enrollment> findByStatusIgnoreCase(String status);
}