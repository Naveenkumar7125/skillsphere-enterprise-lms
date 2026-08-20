package com.skillsphere.batch.repository;

import com.skillsphere.batch.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {
}
