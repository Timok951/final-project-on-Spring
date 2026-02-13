package com.example.databasework.dto;

import com.example.databasework.model.UserModel;

public record UserDto(
        Long id,
        String username,
        String email,
        String password,
        Long roleId,
        String roleName,     // ← String!
        String groupName
) {
    public static UserDto from(UserModel user) {
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                null,
                user.getRole() != null ? user.getRole().getId() : null,
                user.getRole() != null ? user.getRole().getName().name() : "NONE",  // ← .name()!
                user.getGroup() != null ? user.getGroup().getName() : "NONE"
        );
    }

    public UserModel toModel() {
        UserModel user = new UserModel();
        user.setId(id);
        user.setUsername(username);
        user.setEmail(email);
        return user;
    }
}