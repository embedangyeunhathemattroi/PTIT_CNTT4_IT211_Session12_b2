package com.example.javawebservice_ss12_b2.repository;

import com.example.javawebservice_ss12_b2.model.Course;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();
    private Long idCounter = 1L;

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Course save(Course course) {
        course.setId(idCounter++);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course updated) {
        Course course = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setCourseName(updated.getCourseName());
        course.setInstructor(updated.getInstructor());
        course.setDurationHours(updated.getDurationHours());
        course.setFee(updated.getFee());

        return course;
    }

    public void delete(Long id) {
        Course course = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courses.remove(course);
    }
}