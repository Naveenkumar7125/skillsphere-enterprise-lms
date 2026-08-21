package com.example.repository;

import com.example.entity.CourseMaterial;
import com.example.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseMaterialRepository extends JpaRepository<CourseMaterial, Long> {

    List<CourseMaterial> findByTopic(Topic topic);

    List<CourseMaterial> findByTopicId(Long topicId);

    List<CourseMaterial> findByMaterialTypeIgnoreCase(String materialType);

    boolean existsByTopicAndTitleIgnoreCase(
            Topic topic,
            String title
    );
}