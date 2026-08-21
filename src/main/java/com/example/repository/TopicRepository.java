package com.example.repository;

import com.example.entity.CourseModule;
import com.example.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    List<Topic> findByCourseModule(CourseModule courseModule);

    List<Topic> findByCourseModuleIdOrderByTopicOrderAsc(Long courseModuleId);

    boolean existsByCourseModuleAndTitleIgnoreCase(
            CourseModule courseModule,
            String title
    );
}