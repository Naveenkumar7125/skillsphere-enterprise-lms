package com.skillsphere.auth.repository;

import com.skillsphere.auth.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
