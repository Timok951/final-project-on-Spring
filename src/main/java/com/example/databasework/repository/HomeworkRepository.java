package com.example.databasework.repository;

import com.example.databasework.model.HomeworkModel;
import com.example.databasework.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HomeworkRepository extends JpaRepository<HomeworkModel, Long> {

    List<HomeworkModel> findByTeacherId(Long teacherId);
    List<HomeworkModel> findByCourseId(Long courseId);

    List<HomeworkModel> findByAssignedStudents(UserModel student);
}