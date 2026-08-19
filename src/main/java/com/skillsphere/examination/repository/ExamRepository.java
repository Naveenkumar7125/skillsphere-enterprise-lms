package com.skillsphere.examination.repository;

import com.skillsphere.examination.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepository extends JpaRepository<Exam, Long> {
}
