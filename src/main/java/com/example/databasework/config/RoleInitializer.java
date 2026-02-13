package com.example.databasework.config;

import com.example.databasework.model.RoleEnum;
import com.example.databasework.model.RoleModel;
import com.example.databasework.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        for (RoleEnum role : RoleEnum.values()) {
            if (!roleRepository.existsByName(role)) {
                roleRepository.save(RoleModel.builder()
                        .name(role)
                        .build());
                System.out.println("Role " + role + " created.");
            }
        }
    }
}