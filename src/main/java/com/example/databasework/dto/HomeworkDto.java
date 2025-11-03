package com.example.databasework.dto;

import com.example.databasework.model.HomeworkModel;

import java.time.LocalDate;

public record HomeworkDto(
        Long id,
        String title,
        String description,
        LocalDate dueDate,
        Long teacherId,
        String teacherName,
        Long courseId,
        String courseName,
        int assignedStudentsCount,
        int submissionCount
) {
    public static HomeworkDto from(HomeworkModel h) {
        return new HomeworkDto(
                h.getId(),
                h.getTitle(),
                h.getDescription(),
                h.getDueDate(),
                h.getTeacher() != null ? h.getTeacher().getId() : null,
                h.getTeacher() != null ? h.getTeacher().getUsername() : "—",
                h.getCourse() != null ? h.getCourse().getId() : null,
                h.getCourse() != null ? h.getCourse().getTitle() : "—",
                h.getAssignedStudents() != null ? h.getAssignedStudents().size() : 0,
                h.getSubmissions() != null ? h.getSubmissions().size() : 0
        );
    }
}