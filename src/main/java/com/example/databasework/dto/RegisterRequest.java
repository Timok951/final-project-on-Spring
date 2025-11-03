package com.example.databasework.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Модель данных для регистрации пользователя")
public class RegisterRequest {

    @Schema(description = "Имя пользователя", example = "john_doe")
    private String username;

    @Schema(description = "Пароль", example = "Password123!")
    private String password;

    @Schema(description = "Email пользователя", example = "john@example.com")
    private String email;

    @Schema(description = "Роль (USER, TEACHER, ADMIN)", example = "USER")
    private String role;

    // геттеры и сеттеры
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
