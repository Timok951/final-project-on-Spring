package com.example.databasework.dto;

import com.example.databasework.model.DepartmentModel;

public record DepartmentDto(Long id, String name) {
    public static DepartmentDto from(DepartmentModel dept) {
        return new DepartmentDto(dept.getId(), dept.getName());
    }
}