package com.example.repository;

import com.example.entity.Batch;
import com.example.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BatchRepository extends JpaRepository<Batch, Long> {

    List<Batch> findByCourse(Course course);

    List<Batch> findByCourseId(Long courseId);

    List<Batch> findByStatusIgnoreCase(String status);

    Optional<Batch> findByBatchNameIgnoreCase(String batchName);

    boolean existsByBatchNameIgnoreCase(String batchName);
}