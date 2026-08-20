package com.skillsphere.examination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillsphere.examination.entity.Answer;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
	

    List<Answer> findByAttempt_Id(Long attemptId);
    
    Optional<Answer> findByAttempt_IdAndQuestion_Id(Long attemptId, Long questionId);
}
