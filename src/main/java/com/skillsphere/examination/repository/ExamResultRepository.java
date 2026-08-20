package com.skillsphere.examination.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillsphere.examination.entity.ExamResult;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {
	
	Optional<ExamResult> findByAttempt_Id(Long attemptId);
}
