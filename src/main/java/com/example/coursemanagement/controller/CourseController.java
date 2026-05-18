package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.model.Enrollment;
import com.example.coursemanagement.service.CourseService;
import com.example.coursemanagement.service.EnrollmentService;
import com.example.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final InstructorService instructorService;

    @Autowired
    public CourseController(CourseService courseService,
                            EnrollmentService enrollmentService,
                            InstructorService instructorService) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        return ResponseEntity.ok(ApiResponse.success("Fetched courses successfully", courseService.getAllCourses()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        try {
            Course course = courseService.getCourseById(id);
            return ResponseEntity.ok(ApiResponse.success("Fetched course successfully", course));
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail(ex.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course) {
        if (course == null
                || course.getTitle() == null
                || course.getStatus() == null
                || course.getInstructorId() == null) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("Title, status and instructorId are required"));
        }

        if (!instructorService.instructorExists(course.getInstructorId())) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("Instructor does not exist"));
        }

        Course created = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created course successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        if (course == null
                || course.getTitle() == null
                || course.getStatus() == null
                || course.getInstructorId() == null) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("Title, status and instructorId are required"));
        }

        if (!instructorService.instructorExists(course.getInstructorId())) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("Instructor does not exist"));
        }

        try {
            Course updated = courseService.updateCourse(id, course);
            return ResponseEntity.ok(ApiResponse.success("Updated course successfully", updated));
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail(ex.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable Long id) {
        try {
            Course deleted = courseService.deleteCourseById(id);
            return ResponseEntity.ok(ApiResponse.success("Deleted course successfully", deleted));
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail(ex.getMessage()));
        }
    }

    @GetMapping("/{id}/enrollments")
    public ResponseEntity<ApiResponse<List<Enrollment>>> getEnrollmentsByCourse(@PathVariable Long id) {
        try {
            courseService.getCourseById(id);
            return ResponseEntity.ok(
                    ApiResponse.success("Fetched course enrollments successfully", enrollmentService.getEnrollmentsByCourseId(id))
            );
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail(ex.getMessage()));
        }
    }
}
