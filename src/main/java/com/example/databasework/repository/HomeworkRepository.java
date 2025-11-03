package com.example.databasework.repository;

import com.example.databasework.model.HomeworkModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HomeworkRepository extends JpaRepository<HomeworkModel, Long> {
    List<HomeworkModel> findByTeacherId(Long teacherId);
    List<HomeworkModel> findByCourseId(Long courseId);
}
