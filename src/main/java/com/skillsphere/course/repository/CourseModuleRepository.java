package com.skillsphere.course.repository;

import com.skillsphere.course.entity.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseModuleRepository extends JpaRepository<CourseModule, Long> {
}
