package com.example.repository;

import com.example.entity.Batch;
import com.example.entity.BatchStudent;
import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BatchStudentRepository extends JpaRepository<BatchStudent, Long> {

    List<BatchStudent> findByBatch(Batch batch);

    List<BatchStudent> findByBatchId(Long batchId);

    List<BatchStudent> findByStudent(User student);

    List<BatchStudent> findByStudentId(Long studentId);

    Optional<BatchStudent> findByBatchAndStudent(
            Batch batch,
            User student
    );

    boolean existsByBatchAndStudent(
            Batch batch,
            User student
    );

    void deleteByBatchAndStudent(
            Batch batch,
            User student
    );
}