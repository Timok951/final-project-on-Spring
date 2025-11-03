package com.example.databasework.repository;

import com.example.databasework.model.SubmissionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<SubmissionModel, Long> {
    List<SubmissionModel> findByHomeworkId(Long homeworkId);
    List<SubmissionModel> findByStudentId(Long studentId);
}
