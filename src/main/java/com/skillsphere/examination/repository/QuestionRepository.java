package com.skillsphere.examination.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillsphere.examination.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
	

    List<Question> findByExam_Id(Long examId);
}


