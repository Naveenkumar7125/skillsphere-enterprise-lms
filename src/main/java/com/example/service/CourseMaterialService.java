package com.example.service;

import com.example.entity.CourseMaterial;
import com.example.entity.Topic;
import com.example.repository.CourseMaterialRepository;
import com.example.repository.TopicRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseMaterialService {

    private final CourseMaterialRepository courseMaterialRepository;
    private final TopicRepository topicRepository;

    public CourseMaterialService(
            CourseMaterialRepository courseMaterialRepository,
            TopicRepository topicRepository) {

        this.courseMaterialRepository = courseMaterialRepository;
        this.topicRepository = topicRepository;
    }

    // Create Course Material
    public CourseMaterial createMaterial(
            Long topicId,
            CourseMaterial material) {

        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Topic not found with id: " + topicId));

        if (courseMaterialRepository
                .existsByTopicAndTitleIgnoreCase(
                        topic,
                        material.getTitle())) {

            throw new RuntimeException(
                    "Material with this title already exists in the topic");
        }

        material.setTopic(topic);

        return courseMaterialRepository.save(material);
    }

    // Get All Materials
    public List<CourseMaterial> getAllMaterials() {

        return courseMaterialRepository.findAll();
    }

    // Get Materials by Topic
    public List<CourseMaterial> getMaterialsByTopic(Long topicId) {

        return courseMaterialRepository.findByTopicId(topicId);
    }

    // Get Material by ID
    public CourseMaterial getMaterialById(Long id) {

        return courseMaterialRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course material not found with id: " + id));
    }

    // Get Materials by Type
    public List<CourseMaterial> getMaterialsByType(
            String materialType) {

        return courseMaterialRepository
                .findByMaterialTypeIgnoreCase(materialType);
    }

    // Update Material
    public CourseMaterial updateMaterial(
            Long id,
            CourseMaterial materialDetails) {

        CourseMaterial material = getMaterialById(id);

        material.setTitle(materialDetails.getTitle());
        material.setDescription(materialDetails.getDescription());
        material.setMaterialType(materialDetails.getMaterialType());
        material.setFileUrl(materialDetails.getFileUrl());

        return courseMaterialRepository.save(material);
    }

    // Delete Material
    public void deleteMaterial(Long id) {

        CourseMaterial material = getMaterialById(id);

        courseMaterialRepository.delete(material);
    }
}