package com.example.databasework.dto;

import com.example.databasework.model.CourseModel;

public record CourseDto(Long id, String title, String departmentName) {
    public static CourseDto from(CourseModel course) {
        return new CourseDto(
                course.getId(),
                course.getTitle(),
                course.getDepartment() != null ? course.getDepartment().getName() : "NONE"
        );
    }
}