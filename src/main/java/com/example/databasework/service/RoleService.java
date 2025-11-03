package com.example.databasework.service;

import com.example.databasework.model.RoleModel;
import java.util.List;
import java.util.Optional;

public interface RoleService {
    List<RoleModel> getAllRoles();
    Optional<RoleModel> getRoleById(Long id);
    RoleModel saveRole(RoleModel role);
    void deleteRole(Long id);
}
