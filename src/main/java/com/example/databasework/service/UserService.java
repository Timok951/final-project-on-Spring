package com.example.databasework.service;

import com.example.databasework.dto.UserDto;
import com.example.databasework.model.UserModel;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserModel> getAllUsers();
    Optional<UserModel> getUserById(Long id);
    UserModel saveUser(UserModel user);  // ← ОСТАВЬ saveUser()
    void deleteUser(Long id);

    List<UserDto> getAllUsersDto();
    UserModel createUser(UserDto dto);
    Optional<UserModel> updateUser(Long id, UserDto dto);
    Optional<UserDto> getUserByIdDto(Long id);
}