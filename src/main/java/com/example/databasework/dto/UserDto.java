package com.example.databasework.dto;

import com.example.databasework.model.UserModel;


public record UserDto(
        Long id,              // null при создании
        String username,
        String email,
        String password,      // null при чтении
        String roleName       // "ADMIN", "TEACHER", "STUDENT"
) {
    // Из модели в DTO
    public static UserDto from(UserModel u) {
        return new UserDto(u.getId(), u.getUsername(), u.getEmail(), null, u.getRole().getName());
    }

    // Из DTO в модель (для создания/обновления)
    public UserModel toModel() {
        UserModel user = new UserModel();
        user.setId(this.id());
        user.setUsername(this.username());
        user.setEmail(this.email());
        if (this.password() != null) {
            user.setPassword(this.password()); // Захэшируем в сервисе!
        }
        return user;
    }
}