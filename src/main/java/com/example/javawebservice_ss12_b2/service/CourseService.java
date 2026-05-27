package com.example.javawebservice_ss12_b2.service;

import com.example.javawebservice_ss12_b2.model.Course;
import com.example.javawebservice_ss12_b2.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseService.class);

    private final CourseRepository repository;

    public List<Course> getAll() {
        return repository.findAll();
    }

    public Course getById(Long id) {
        return repository.findById(id)
                .orElse(null);
    }

    public Course create(Course course) {
        Course saved = repository.save(course);
        log.info("Course created successfully: {}", saved);
        return saved;
    }

    public Course update(Long id, Course course) {
        Course updated = repository.update(id, course);
        log.info("Course updated successfully: {}", updated);
        return updated;
    }

    public void delete(Long id) {
        repository.delete(id);
        log.info("Course deleted successfully: id={}", id);
    }

    public boolean exists(Long id) {
        return repository.findById(id).isPresent();
    }
}