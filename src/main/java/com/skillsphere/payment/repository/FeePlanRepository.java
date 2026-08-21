package com.skillsphere.payment.repository;

import com.skillsphere.payment.entity.FeePlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeePlanRepository extends JpaRepository<FeePlan, Long> {
}
