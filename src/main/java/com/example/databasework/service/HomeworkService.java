package com.example.databasework.service;

import com.example.databasework.model.HomeworkModel;
import com.example.databasework.model.UserModel;

import java.util.List;
import java.util.Optional;

public interface HomeworkService {

    List<HomeworkModel> getAllHomeworks();

    Optional<HomeworkModel> getHomeworkById(Long id);

    HomeworkModel createHomework(HomeworkModel homework);

    HomeworkModel updateHomework(Long id, HomeworkModel homeworkDetails);

    void deleteHomework(Long id);

    // ← ТОЛЬКО СИГНАТУРА! БЕЗ ТЕЛА!
    List<HomeworkModel> getHomeworksForStudent(UserModel student);
}