package com.skillsphere.examination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillsphere.examination.entity.ExamAttempt;
import com.skillsphere.examination.enums.ExamAttemptStatus;

public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Long> {
	
	 long countByExam_IdAndStudent_Id(Long examId, Long studentId);

	    List<ExamAttempt> findByExam_IdAndStudent_Id(
	            Long examId,
	            Long studentId
	    );

	    Optional<ExamAttempt> findByExam_IdAndStudent_IdAndStatus(
	            Long examId,
	            Long studentId,
	            ExamAttemptStatus status
	    );
}
