package com.example.databasework.service.impl;

import com.example.databasework.model.RoleModel;
import com.example.databasework.repository.RoleRepository;
import com.example.databasework.service.RoleService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<RoleModel> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<RoleModel> getRoleById(Long id) {
        return roleRepository.findById(id);
    }

    @Override
    public RoleModel saveRole(RoleModel role) {
        return roleRepository.save(role);
    }

    @Override
    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new EntityNotFoundException("Role not found");
        }
        roleRepository.deleteById(id);
    }
}
