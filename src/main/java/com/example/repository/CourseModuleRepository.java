package com.example.repository;

import com.example.entity.Course;
import com.example.entity.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseModuleRepository extends JpaRepository<CourseModule, Long> {

    List<CourseModule> findByCourse(Course course);

    List<CourseModule> findByCourseIdOrderByModuleOrderAsc(Long courseId);

    boolean existsByCourseAndTitleIgnoreCase(Course course, String title);
}