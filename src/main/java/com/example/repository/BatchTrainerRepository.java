package com.example.repository;

import com.example.entity.Batch;
import com.example.entity.BatchTrainer;
import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BatchTrainerRepository extends JpaRepository<BatchTrainer, Long> {

    List<BatchTrainer> findByBatch(Batch batch);

    List<BatchTrainer> findByBatchId(Long batchId);

    List<BatchTrainer> findByTrainer(User trainer);

    List<BatchTrainer> findByTrainerId(Long trainerId);

    Optional<BatchTrainer> findByBatchAndTrainer(
            Batch batch,
            User trainer
    );

    boolean existsByBatchAndTrainer(
            Batch batch,
            User trainer
    );

    void deleteByBatchAndTrainer(
            Batch batch,
            User trainer
    );
}