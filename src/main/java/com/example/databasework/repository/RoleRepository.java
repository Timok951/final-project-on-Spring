package com.example.databasework.repository;

import com.example.databasework.model.RoleEnum;
import com.example.databasework.model.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleModel, Long> {
    Optional<RoleModel> findByName(String name);
    boolean existsByName(RoleEnum name);
    Optional<RoleModel> findByName(RoleEnum name);  // ← RoleEnum!
}
