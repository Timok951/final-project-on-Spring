package com.example.databasework.service;

import com.example.databasework.model.DepartmentModel;
import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    List<DepartmentModel> getAllDepartments();
    Optional<DepartmentModel> getDepartmentById(Long id);
    DepartmentModel saveDepartment(DepartmentModel department);
    void deleteDepartment(Long id);
}
