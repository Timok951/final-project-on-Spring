package com.example.databasework.controller.api;

import com.example.databasework.dto.SubmissionDto;
import com.example.databasework.model.SubmissionModel;
import com.example.databasework.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT')")
public class SubmissionApiController {

    private final SubmissionService submissionService;

    @GetMapping
    public List<SubmissionDto> getAll() {
        return submissionService.getAllSubmissionsDto();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubmissionDto> getById(@PathVariable Long id) {
        return submissionService.getSubmissionById(id)
                .map(SubmissionDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public ResponseEntity<SubmissionDto> create(@RequestBody SubmissionDto dto) {
        SubmissionModel created = submissionService.createSubmission(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(SubmissionDto.from(created));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ResponseEntity<SubmissionDto> update(@PathVariable Long id, @RequestBody SubmissionDto dto) {
        return submissionService.updateSubmission(id, dto)
                .map(SubmissionDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
