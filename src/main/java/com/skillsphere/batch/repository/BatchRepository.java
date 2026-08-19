package com.skillsphere.batch.repository;

import com.skillsphere.batch.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchRepository extends JpaRepository<Batch, Long> {
}
