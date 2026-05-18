package com.example.coursemanagement.repository;

import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();
    private Long nextId = 3L;

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "a.nguyen@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "b.tran@example.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(Long id) {
        return instructors.stream().filter(i -> i.getId().equals(id)).findFirst();
    }

    public Instructor create(Instructor instructor) {
        Instructor newInstructor = new Instructor(nextId, instructor.getName(), instructor.getEmail());
        instructors.add(newInstructor);
        nextId++;
        return newInstructor;
    }

    public Instructor update(Long id, Instructor instructor) {
        Instructor current = findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        current.setName(instructor.getName());
        current.setEmail(instructor.getEmail());
        return current;
    }

    public Instructor deleteById(Long id) {
        Instructor existing = findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        instructors.remove(existing);
        return existing;
    }
}
