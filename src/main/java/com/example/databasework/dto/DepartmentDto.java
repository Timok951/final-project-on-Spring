package com.example.databasework.dto;


import com.example.databasework.model.DepartmentModel;

public record DepartmentDto(
        Long id,
        String name,
        int courseCount
) {
    public static DepartmentDto from(DepartmentModel d) {
        return new DepartmentDto(
                d.getId(),
                d.getName(),
                d.getCourses() != null ? d.getCourses().size() : 0
        );
    }
}