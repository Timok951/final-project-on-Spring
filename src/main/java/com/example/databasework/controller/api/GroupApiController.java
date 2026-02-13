package com.example.databasework.controller.api;

import com.example.databasework.dto.GroupDto;
import com.example.databasework.model.GroupModel;
import com.example.databasework.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupApiController {

    private final GroupService groupService;

    @GetMapping
    public List<GroupDto> getAllGroups() {
        return groupService.getAllGroups().stream()
                .map(g -> new GroupDto(g.getId(), g.getName()))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupDto> getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id)
                .map(GroupDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<GroupDto> createGroup(@RequestBody Map<String, String> data) {
        GroupModel group = new GroupModel();
        group.setName(data.get("name"));
        GroupModel saved = groupService.saveGroup(group);
        return new ResponseEntity<>(GroupDto.from(saved), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupDto> updateGroup(@PathVariable Long id, @RequestBody Map<String, String> data) {
        return groupService.getGroupById(id)
                .map(existing -> {
                    existing.setName(data.get("name"));
                    GroupModel updated = groupService.saveGroup(existing);
                    return ResponseEntity.ok(GroupDto.from(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
        return ResponseEntity.noContent().build();
    }
}