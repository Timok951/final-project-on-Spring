package com.example.databasework.dto;


import com.example.databasework.model.SubmissionModel;

import java.time.LocalDateTime;

public record SubmissionDto(
        Long id,
        Long homeworkId,
        String homeworkTitle,
        Long studentId,
        String studentUsername,
        String answerText,
        String fileUrl,
        LocalDateTime submittedAt,
        Integer grade
) {
    public static SubmissionDto from(SubmissionModel s) {
        return new SubmissionDto(
                s.getId(),
                s.getHomework() != null ? s.getHomework().getId() : null,
                s.getHomework() != null ? s.getHomework().getTitle() : null,
                s.getStudent() != null ? s.getStudent().getId() : null,
                s.getStudent() != null ? s.getStudent().getUsername() : null,
                s.getAnswerText(),
                s.getFileUrl(),
                s.getSubmittedAt(),
                s.getGrade()
        );
    }
}