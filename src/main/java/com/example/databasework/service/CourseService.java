package com.example.databasework.service;

import com.example.databasework.model.CourseModel;
import java.util.List;
import java.util.Optional;

public interface CourseService {
    List<CourseModel> getAllCourses();
    Optional<CourseModel> getCourseById(Long id);
    CourseModel saveCourse(CourseModel course);
    void deleteCourse(Long id);
}
