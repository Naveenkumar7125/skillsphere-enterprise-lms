package com.skillsphere.examination.repository;

import com.skillsphere.examination.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
}
