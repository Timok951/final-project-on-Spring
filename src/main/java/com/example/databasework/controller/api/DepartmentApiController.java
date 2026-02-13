package com.example.databasework.controller.api;

import com.example.databasework.dto.DepartmentDto;
import com.example.databasework.model.DepartmentModel;
import com.example.databasework.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentApiController {

    private final DepartmentService departmentService;

    @GetMapping
    public List<DepartmentDto> getAllDepartments() {
        return departmentService.getAllDepartments().stream()
                .map(d -> new DepartmentDto(d.getId(), d.getName()))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDto> getById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id)
                .map(DepartmentDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<DepartmentDto> create(@RequestBody Map<String, String> data) {
        DepartmentModel dep = new DepartmentModel();
        dep.setName(data.get("name"));
        DepartmentModel saved = departmentService.saveDepartment(dep);
        return new ResponseEntity<>(DepartmentDto.from(saved), HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentDto> update(@PathVariable Long id, @RequestBody Map<String, String> data) {
        return departmentService.getDepartmentById(id)
                .map(existing -> {
                    existing.setName(data.get("name"));
                    DepartmentModel updated = departmentService.saveDepartment(existing);
                    return ResponseEntity.ok(DepartmentDto.from(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}