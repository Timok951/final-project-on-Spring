package com.example.databasework.service.impl;

import com.example.databasework.model.DepartmentModel;
import com.example.databasework.repository.DepartmentRepository;
import com.example.databasework.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<DepartmentModel> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Optional<DepartmentModel> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    @Override
    public DepartmentModel saveDepartment(DepartmentModel department) {
        return departmentRepository.save(department);
    }

    @Override
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}
