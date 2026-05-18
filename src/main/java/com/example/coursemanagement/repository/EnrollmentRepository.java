package com.example.coursemanagement.repository;

import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();
    private Long nextId = 4L;

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1L, "Le Minh C", 1L));
        enrollments.add(new Enrollment(2L, "Pham Thanh D", 1L));
        enrollments.add(new Enrollment(3L, "Hoang Thu E", 2L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Optional<Enrollment> findById(Long id) {
        return enrollments.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    public Enrollment create(Enrollment enrollment) {
        Enrollment newEnrollment = new Enrollment(nextId, enrollment.getStudentName(), enrollment.getCourseId());
        enrollments.add(newEnrollment);
        nextId++;
        return newEnrollment;
    }

    public Enrollment update(Long id, Enrollment enrollment) {
        Enrollment current = findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + id));
        current.setStudentName(enrollment.getStudentName());
        current.setCourseId(enrollment.getCourseId());
        return current;
    }

    public Enrollment deleteById(Long id) {
        Enrollment existing = findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + id));
        enrollments.remove(existing);
        return existing;
    }
}
