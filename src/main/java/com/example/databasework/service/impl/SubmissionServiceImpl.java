package com.example.databasework.service.impl;

import com.example.databasework.dto.SubmissionDto;
import com.example.databasework.model.HomeworkModel;
import com.example.databasework.model.SubmissionModel;
import com.example.databasework.model.UserModel;
import com.example.databasework.repository.HomeworkRepository;
import com.example.databasework.repository.SubmissionRepository;
import com.example.databasework.repository.UserRepository;
import com.example.databasework.service.SubmissionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final HomeworkRepository homeworkRepository;
    private final UserRepository userRepository;

    @Override
    public List<SubmissionModel> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    @Override
    public Optional<SubmissionModel> getSubmissionById(Long id) {
        return submissionRepository.findById(id);
    }

    @Override
    public SubmissionModel createSubmission(SubmissionModel submission) {
        return submissionRepository.save(submission);
    }

    @Override
    public SubmissionModel updateSubmission(Long id, SubmissionModel updated) {
        SubmissionModel existing = submissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Submission not found"));
        existing.setAnswerText(updated.getAnswerText());
        existing.setFileUrl(updated.getFileUrl());
        existing.setGrade(updated.getGrade());
        existing.setSubmittedAt(updated.getSubmittedAt());
        return submissionRepository.save(existing);
    }

    @Override
    public void deleteSubmission(Long id) {
        submissionRepository.deleteById(id);
    }

    @Override
    public List<SubmissionDto> getAllSubmissionsDto() {
        return submissionRepository.findAll().stream()
                .map(SubmissionDto::from)
                .toList();
    }

    @Override
    public SubmissionModel createSubmission(SubmissionDto dto) {
        SubmissionModel s = new SubmissionModel();
        s.setAnswerText(dto.answerText());
        s.setFileUrl(dto.fileUrl());

        HomeworkModel homework = homeworkRepository.findById(dto.homeworkId())
                .orElseThrow(() -> new EntityNotFoundException("Homework not found"));
        s.setHomework(homework);

        UserModel student = userRepository.findById(dto.studentId())
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        s.setStudent(student);

        return submissionRepository.save(s);
    }

    @Override
    public Optional<SubmissionModel> updateSubmission(Long id, SubmissionDto dto) {
        return submissionRepository.findById(id).map(s -> {
            if (dto.answerText() != null) s.setAnswerText(dto.answerText());
            if (dto.fileUrl() != null) s.setFileUrl(dto.fileUrl());
            if (dto.grade() != null) s.setGrade(dto.grade());
            return submissionRepository.save(s);
        });
    }
}