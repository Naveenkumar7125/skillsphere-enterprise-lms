package com.example.service;

import com.example.entity.CourseModule;
import com.example.entity.Topic;
import com.example.repository.CourseModuleRepository;
import com.example.repository.TopicRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    private final TopicRepository topicRepository;
    private final CourseModuleRepository courseModuleRepository;

    public TopicService(
            TopicRepository topicRepository,
            CourseModuleRepository courseModuleRepository) {

        this.topicRepository = topicRepository;
        this.courseModuleRepository = courseModuleRepository;
    }

    // Create Topic
    public Topic createTopic(Long moduleId, Topic topic) {

        CourseModule courseModule = courseModuleRepository.findById(moduleId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course module not found with id: " + moduleId));

        if (topicRepository.existsByCourseModuleAndTitleIgnoreCase(
                courseModule, topic.getTitle())) {

            throw new RuntimeException(
                    "Topic with this title already exists in the module");
        }

        topic.setCourseModule(courseModule);

        return topicRepository.save(topic);
    }

    // Get All Topics
    public List<Topic> getAllTopics() {

        return topicRepository.findAll();
    }

    // Get Topics by Module
    public List<Topic> getTopicsByModule(Long moduleId) {

        return topicRepository
                .findByCourseModuleIdOrderByTopicOrderAsc(moduleId);
    }

    // Get Topic by ID
    public Topic getTopicById(Long id) {

        return topicRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Topic not found with id: " + id));
    }

    // Update Topic
    public Topic updateTopic(Long id, Topic topicDetails) {

        Topic topic = getTopicById(id);

        topic.setTitle(topicDetails.getTitle());
        topic.setDescription(topicDetails.getDescription());
        topic.setTopicOrder(topicDetails.getTopicOrder());

        return topicRepository.save(topic);
    }

    // Delete Topic
    public void deleteTopic(Long id) {

        Topic topic = getTopicById(id);

        topicRepository.delete(topic);
    }
}