package com.skillsphere.payment.repository;

import com.skillsphere.payment.entity.FeePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeePlanRepository extends JpaRepository<FeePlan, Long> {
    List<FeePlan> findByCourseId(Long courseId);
}
