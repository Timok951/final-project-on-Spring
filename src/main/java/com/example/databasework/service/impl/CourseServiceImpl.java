package com.example.databasework.service.impl;

import com.example.databasework.model.CourseModel;
import com.example.databasework.repository.CourseRepository;
import com.example.databasework.service.CourseService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseModel> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Optional<CourseModel> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    @Override
    public CourseModel saveCourse(CourseModel course) {
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new EntityNotFoundException("Course not found");
        }
        courseRepository.deleteById(id);
    }
}
