package com.example.service;

import com.example.entity.Course;
import com.example.entity.CourseModule;
import com.example.repository.CourseModuleRepository;
import com.example.repository.CourseRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseModuleService {

    private final CourseModuleRepository courseModuleRepository;
    private final CourseRepository courseRepository;

    public CourseModuleService(
            CourseModuleRepository courseModuleRepository,
            CourseRepository courseRepository) {

        this.courseModuleRepository = courseModuleRepository;
        this.courseRepository = courseRepository;
    }

    // Create Module
    public CourseModule createModule(
            Long courseId,
            CourseModule courseModule) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found with id: " + courseId));

        if (courseModuleRepository.existsByCourseAndTitleIgnoreCase(
                course, courseModule.getTitle())) {

            throw new RuntimeException(
                    "Module with this title already exists in the course");
        }

        courseModule.setCourse(course);

        return courseModuleRepository.save(courseModule);
    }

    // Get All Modules
    public List<CourseModule> getAllModules() {

        return courseModuleRepository.findAll();
    }

    // Get Modules by Course
    public List<CourseModule> getModulesByCourse(Long courseId) {

        return courseModuleRepository
                .findByCourseIdOrderByModuleOrderAsc(courseId);
    }

    // Get Module by ID
    public CourseModule getModuleById(Long id) {

        return courseModuleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course module not found with id: " + id));
    }

    // Update Module
    public CourseModule updateModule(
            Long id,
            CourseModule moduleDetails) {

        CourseModule module = getModuleById(id);

        module.setTitle(moduleDetails.getTitle());
        module.setDescription(moduleDetails.getDescription());
        module.setModuleOrder(moduleDetails.getModuleOrder());

        return courseModuleRepository.save(module);
    }

    // Delete Module
    public void deleteModule(Long id) {

        CourseModule module = getModuleById(id);

        courseModuleRepository.delete(module);
    }
}