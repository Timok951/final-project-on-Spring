package com.example.databasework.service;

import com.example.databasework.dto.SubmissionDto;
import com.example.databasework.model.SubmissionModel;
import java.util.List;
import java.util.Optional;

public interface SubmissionService {
    List<SubmissionModel> getAllSubmissions();
    Optional<SubmissionModel> getSubmissionById(Long id);
    SubmissionModel createSubmission(SubmissionModel submission);
    SubmissionModel updateSubmission(Long id, SubmissionModel updated);
    void deleteSubmission(Long id);

    List<SubmissionDto> getAllSubmissionsDto();
    SubmissionModel createSubmission(SubmissionDto dto);
    Optional<SubmissionModel> updateSubmission(Long id, SubmissionDto dto);
}
