package com.example.databasework.dto;


import com.example.databasework.model.CourseModel;

public record CourseDto(
        Long id,
        String title,
        String description,
        Long departmentId,
        String departmentName,
        int homeworkCount
) {
    public static CourseDto from(CourseModel c) {
        return new CourseDto(
                c.getId(),
                c.getTitle(),
                c.getDescription(),
                c.getDepartment() != null ? c.getDepartment().getId() : null,
                c.getDepartment() != null ? c.getDepartment().getName() : "—",
                c.getHomeworks() != null ? c.getHomeworks().size() : 0
        );
    }
}