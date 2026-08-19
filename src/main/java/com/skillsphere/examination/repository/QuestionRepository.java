package com.skillsphere.examination.repository;

import com.skillsphere.examination.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
