package com.example.service;

import com.example.entity.Course;
import com.example.repository.CourseRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Create Course
    public Course createCourse(Course course) {

        if (courseRepository.existsByTitleIgnoreCase(course.getTitle())) {
            throw new RuntimeException("Course with this title already exists");
        }

        return courseRepository.save(course);
    }

    // Get All Courses
    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }

    // Get Course by ID
    public Course getCourseById(Long id) {

        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id: " + id));
    }

    // Update Course
    public Course updateCourse(Long id, Course courseDetails) {

        Course course = getCourseById(id);

        course.setTitle(courseDetails.getTitle());
        course.setDescription(courseDetails.getDescription());
        course.setCategory(courseDetails.getCategory());
        course.setDuration(courseDetails.getDuration());
        course.setFee(courseDetails.getFee());

        return courseRepository.save(course);
    }

    // Delete Course
    public void deleteCourse(Long id) {

        Course course = getCourseById(id);

        courseRepository.delete(course);
    }

    // Search Course by Title
    public List<Course> searchCourses(String title) {

        return courseRepository.findByTitleContainingIgnoreCase(title);
    }

    // Get Courses by Category
    public List<Course> getCoursesByCategory(String category) {

        return courseRepository.findByCategory(category);
    }
}