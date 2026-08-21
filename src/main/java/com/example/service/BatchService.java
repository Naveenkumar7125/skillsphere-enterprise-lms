package com.example.service;

import com.example.entity.Batch;
import com.example.entity.Course;
import com.example.repository.BatchRepository;
import com.example.repository.CourseRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BatchService {

    private final BatchRepository batchRepository;
    private final CourseRepository courseRepository;

    public BatchService(
            BatchRepository batchRepository,
            CourseRepository courseRepository) {

        this.batchRepository = batchRepository;
        this.courseRepository = courseRepository;
    }

    // Create Batch
    public Batch createBatch(Long courseId, Batch batch) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found with id: " + courseId));

        if (batchRepository.existsByBatchNameIgnoreCase(
                batch.getBatchName())) {

            throw new RuntimeException(
                    "Batch with this name already exists");
        }

        batch.setCourse(course);

        if (batch.getCreatedAt() == null) {
            batch.setCreatedAt(LocalDateTime.now());
        }

        if (batch.getStatus() == null ||
                batch.getStatus().isBlank()) {

            batch.setStatus("UPCOMING");
        }

        return batchRepository.save(batch);
    }

    // Get All Batches
    public List<Batch> getAllBatches() {

        return batchRepository.findAll();
    }

    // Get Batch by ID
    public Batch getBatchById(Long id) {

        return batchRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Batch not found with id: " + id));
    }

    // Get Batches by Course
    public List<Batch> getBatchesByCourse(Long courseId) {

        return batchRepository.findByCourseId(courseId);
    }

    // Get Batches by Status
    public List<Batch> getBatchesByStatus(String status) {

        return batchRepository.findByStatusIgnoreCase(status);
    }

    // Update Batch
    public Batch updateBatch(
            Long id,
            Batch batchDetails) {

        Batch batch = getBatchById(id);

        batch.setBatchName(batchDetails.getBatchName());
        batch.setStartDate(batchDetails.getStartDate());
        batch.setEndDate(batchDetails.getEndDate());
        batch.setCapacity(batchDetails.getCapacity());
        batch.setStatus(batchDetails.getStatus());

        return batchRepository.save(batch);
    }

    // Delete Batch
    public void deleteBatch(Long id) {

        Batch batch = getBatchById(id);

        batchRepository.delete(batch);
    }
}