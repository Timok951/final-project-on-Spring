package com.example.databasework.service.impl;

import com.example.databasework.model.HomeworkModel;
import com.example.databasework.model.UserModel;
import com.example.databasework.repository.HomeworkRepository;
import com.example.databasework.service.HomeworkService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    private final HomeworkRepository homeworkRepository;

    public HomeworkServiceImpl(HomeworkRepository homeworkRepository) {
        this.homeworkRepository = homeworkRepository;
    }

    @Override
    public List<HomeworkModel> getAllHomeworks() {
        return homeworkRepository.findAll();
    }

    @Override
    public Optional<HomeworkModel> getHomeworkById(Long id) {
        return homeworkRepository.findById(id);
    }

    @Override
    public HomeworkModel createHomework(HomeworkModel homework) {
        return homeworkRepository.save(homework);
    }

    @Override
    public HomeworkModel updateHomework(Long id, HomeworkModel homeworkDetails) {
        HomeworkModel existing = homeworkRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Homework not found"));
        existing.setTitle(homeworkDetails.getTitle());
        existing.setDescription(homeworkDetails.getDescription());
        existing.setDueDate(homeworkDetails.getDueDate());
        existing.setCourse(homeworkDetails.getCourse());
        existing.setTeacher(homeworkDetails.getTeacher());
        existing.setAssignedStudents(homeworkDetails.getAssignedStudents());
        return homeworkRepository.save(existing);
    }

    @Override
    public void deleteHomework(Long id) {
        homeworkRepository.deleteById(id);
    }

    @Override
    public List<HomeworkModel> getHomeworksForStudent(UserModel student) {
        return homeworkRepository.findByAssignedStudents(student);
    }
}
