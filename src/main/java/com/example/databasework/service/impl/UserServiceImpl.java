package com.example.databasework.service.impl;

import com.example.databasework.dto.UserDto;
import com.example.databasework.model.UserModel;
import com.example.databasework.repository.RoleRepository;
import com.example.databasework.repository.UserRepository;
import com.example.databasework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<UserModel> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public UserModel saveUser(UserModel user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public List<UserDto> getAllUsersDto() {
        return userRepository.findAll().stream()
                .map(UserDto::from)
                .collect(Collectors.toList());
    }

    @Override
    public UserModel createUser(UserDto dto) {
        UserModel user = dto.toModel();
        user.setPassword(passwordEncoder.encode(dto.password())); // ← password() ЕСТЬ!
        user.setRole(roleRepository.findByName(dto.roleName())
                .orElseThrow(() -> new RuntimeException("Роль не найдена: " + dto.roleName())));
        return userRepository.save(user);
    }

    @Override
    public Optional<UserModel> updateUser(Long id, UserDto dto) {
        return userRepository.findById(id).map(user -> {
            user.setUsername(dto.username());
            user.setEmail(dto.email());
            if (dto.password() != null && !dto.password().isBlank()) {
                user.setPassword(passwordEncoder.encode(dto.password()));
            }
            user.setRole(roleRepository.findByName(dto.roleName())
                    .orElseThrow(() -> new RuntimeException("Роль не найдена")));
            return userRepository.save(user);
        });
    }

    @Override
    public Optional<UserDto> getUserByIdDto(Long id) {
        return userRepository.findById(id).map(UserDto::from);
    }
}