package com.example.coursemanagement.repository;

import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 4L;

    public CourseRepository() {
        courses.add(new Course(1L, "Java Core", "OPEN", 1L));
        courses.add(new Course(2L, "Spring Boot", "OPEN", 1L));
        courses.add(new Course(3L, "Database Basics", "CLOSED", 2L));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(Long id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public List<Course> findByInstructorId(Long instructorId) {
        return courses.stream()
                .filter(course -> course.getInstructorId().equals(instructorId))
                .collect(Collectors.toList());
    }

    public Course create(Course course) {
        Course newCourse = new Course(nextId, course.getTitle(), course.getStatus(), course.getInstructorId());
        courses.add(newCourse);
        nextId++;
        return newCourse;
    }

    public Course update(Long id, Course course) {
        Course current = findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        current.setTitle(course.getTitle());
        current.setStatus(course.getStatus());
        current.setInstructorId(course.getInstructorId());
        return current;
    }

    public Course deleteById(Long id) {
        Course existing = findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        courses.remove(existing);
        return existing;
    }
}
