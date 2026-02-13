package com.example.databasework.dto;

import com.example.databasework.model.GroupModel;

public record GroupDto(Long id, String name) {
    public static GroupDto from(GroupModel group) {
        return new GroupDto(group.getId(), group.getName());
    }
}