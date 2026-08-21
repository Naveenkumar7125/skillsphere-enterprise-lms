package com.example.service;

import com.example.entity.Batch;
import com.example.entity.BatchStudent;
import com.example.entity.BatchTrainer;
import com.example.entity.Enrollment;
import com.example.entity.User;
import com.example.enums.Role;
import com.example.repository.BatchRepository;
import com.example.repository.BatchStudentRepository;
import com.example.repository.BatchTrainerRepository;
import com.example.repository.EnrollmentRepository;
import com.example.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BatchAllocationService {

    private final BatchRepository batchRepository;
    private final BatchStudentRepository batchStudentRepository;
    private final BatchTrainerRepository batchTrainerRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;

    public BatchAllocationService(
            BatchRepository batchRepository,
            BatchStudentRepository batchStudentRepository,
            BatchTrainerRepository batchTrainerRepository,
            EnrollmentRepository enrollmentRepository,
            UserRepository userRepository) {

        this.batchRepository = batchRepository;
        this.batchStudentRepository = batchStudentRepository;
        this.batchTrainerRepository = batchTrainerRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
    }

    // Assign Student to Batch
    public BatchStudent assignStudentToBatch(
            Long batchId,
            Long studentId) {

        Batch batch = batchRepository.findById(batchId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Batch not found with id: " + batchId));

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student not found with id: " + studentId));

        // Check Student Role
        if (student.getRole() != Role.STUDENT) {
            throw new RuntimeException(
                    "User is not a student");
        }

        // Check Enrollment
        Enrollment enrollment =
                enrollmentRepository
                        .findByStudentAndCourse(
                                student,
                                batch.getCourse())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student is not enrolled in this course"));

        // Check Duplicate Assignment
        if (batchStudentRepository.existsByBatchAndStudent(
                batch, student)) {

            throw new RuntimeException(
                    "Student is already assigned to this batch");
        }

        // Check Batch Capacity
        long studentCount =
                batchStudentRepository
                        .findByBatchId(batchId)
                        .size();

        if (studentCount >= batch.getCapacity()) {
            throw new RuntimeException(
                    "Batch capacity is full");
        }

        BatchStudent batchStudent = new BatchStudent();

        batchStudent.setBatch(batch);
        batchStudent.setStudent(student);
        batchStudent.setAssignedAt(LocalDateTime.now());

        return batchStudentRepository.save(batchStudent);
    }

    // Assign Trainer to Batch
    public BatchTrainer assignTrainerToBatch(
            Long batchId,
            Long trainerId) {

        Batch batch = batchRepository.findById(batchId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Batch not found with id: " + batchId));

        User trainer = userRepository.findById(trainerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Trainer not found with id: " + trainerId));

        // Check Trainer Role
        if (trainer.getRole() != Role.TRAINER) {
            throw new RuntimeException(
                    "User is not a trainer");
        }

        // Check Duplicate Assignment
        if (batchTrainerRepository.existsByBatchAndTrainer(
                batch, trainer)) {

            throw new RuntimeException(
                    "Trainer is already assigned to this batch");
        }

        BatchTrainer batchTrainer = new BatchTrainer();

        batchTrainer.setBatch(batch);
        batchTrainer.setTrainer(trainer);
        batchTrainer.setAssignedAt(LocalDateTime.now());

        return batchTrainerRepository.save(batchTrainer);
    }

    // Get Students in a Batch
    public List<BatchStudent> getStudentsByBatch(
            Long batchId) {

        return batchStudentRepository
                .findByBatchId(batchId);
    }

    // Get Trainers in a Batch
    public List<BatchTrainer> getTrainersByBatch(
            Long batchId) {

        return batchTrainerRepository
                .findByBatchId(batchId);
    }

    // Get Batches of a Student
    public List<BatchStudent> getBatchesByStudent(
            Long studentId) {

        return batchStudentRepository
                .findByStudentId(studentId);
    }

    // Get Batches of a Trainer
    public List<BatchTrainer> getBatchesByTrainer(
            Long trainerId) {

        return batchTrainerRepository
                .findByTrainerId(trainerId);
    }

    // Remove Student from Batch
    public void removeStudentFromBatch(
            Long batchId,
            Long studentId) {

        Batch batch = batchRepository.findById(batchId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Batch not found with id: " + batchId));

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student not found with id: " + studentId));

        if (!batchStudentRepository
                .existsByBatchAndStudent(batch, student)) {

            throw new RuntimeException(
                    "Student is not assigned to this batch");
        }

        batchStudentRepository
                .deleteByBatchAndStudent(batch, student);
    }

    // Remove Trainer from Batch
    public void removeTrainerFromBatch(
            Long batchId,
            Long trainerId) {

        Batch batch = batchRepository.findById(batchId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Batch not found with id: " + batchId));

        User trainer = userRepository.findById(trainerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Trainer not found with id: " + trainerId));

        if (!batchTrainerRepository
                .existsByBatchAndTrainer(batch, trainer)) {

            throw new RuntimeException(
                    "Trainer is not assigned to this batch");
        }

        batchTrainerRepository
                .deleteByBatchAndTrainer(batch, trainer);
    }
}