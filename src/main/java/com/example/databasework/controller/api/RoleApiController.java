package com.example.databasework.controller.api;

import com.example.databasework.dto.RoleDto;
import com.example.databasework.model.RoleEnum;
import com.example.databasework.model.RoleModel;
import com.example.databasework.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleApiController {

    private final RoleService roleService;

    public RoleApiController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public List<RoleDto> getAllRoles() {
        return roleService.getAllRoles().stream()
                .map(r -> new RoleDto(r.getId(), r.getName().name()))  // ← .name()!
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleDto> getRoleById(@PathVariable Long id) {
        return roleService.getRoleById(id)
                .map(r -> ResponseEntity.ok(new RoleDto(r.getId(), r.getName().name())))  // ← .name()!
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RoleDto> createRole(@RequestBody RoleDto roleDto) {
        RoleModel role = new RoleModel();
        role.setName(RoleEnum.valueOf(roleDto.name().toUpperCase()));  // ← String → RoleEnum
        RoleModel saved = roleService.saveRole(role);
        return new ResponseEntity<>(new RoleDto(saved.getId(), saved.getName().name()), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleDto> updateRole(@PathVariable Long id, @RequestBody RoleDto roleDto) {
        return roleService.getRoleById(id)
                .map(existing -> {
                    existing.setName(RoleEnum.valueOf(roleDto.name().toUpperCase()));  // ← String → RoleEnum
                    RoleModel updated = roleService.saveRole(existing);
                    return ResponseEntity.ok(new RoleDto(updated.getId(), updated.getName().name()));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }
}