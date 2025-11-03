package com.example.databasework.dto;


import com.example.databasework.model.GroupModel;

public record GroupDto(
        Long id,
        String name,
        int studentCount
) {
    public static GroupDto from(GroupModel g) {
        return new GroupDto(
                g.getId(),
                g.getName(),
                g.getStudents() != null ? g.getStudents().size() : 0
        );
    }
}