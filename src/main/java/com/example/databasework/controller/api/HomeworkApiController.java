package com.example.databasework.controller.api;

import com.example.databasework.dto.HomeworkDto;
import com.example.databasework.dto.SubmissionDto;
import com.example.databasework.model.*;
import com.example.databasework.repository.*;
import com.example.databasework.service.HomeworkService;
import com.example.databasework.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/homeworks")
@RequiredArgsConstructor
public class HomeworkApiController {

    private final HomeworkService homeworkService;
    private final SubmissionService submissionService;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final HomeworkRepository homeworkRepository;

    // === ВСЕ ДЗ ===
    @GetMapping
    public List<HomeworkDto> getAll() {
        return homeworkService.getAllHomeworks().stream()
                .map(HomeworkDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HomeworkDto> getById(@PathVariable Long id) {
        return homeworkService.getHomeworkById(id)
                .map(HomeworkDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // === СОЗДАТЬ ДЗ ===
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public ResponseEntity<HomeworkDto> create(@RequestBody Map<String, Object> data) {
        HomeworkModel hw = new HomeworkModel();
        hw.setTitle((String) data.get("title"));
        hw.setDescription((String) data.get("description"));
        hw.setDueDate(LocalDate.parse((String) data.get("dueDate")));

        Long teacherId = Long.valueOf(data.get("teacherId").toString());
        UserModel teacher = userRepository.findById(teacherId).orElseThrow();
        hw.setTeacher(teacher);

        Long courseId = Long.valueOf(data.get("courseId").toString());
        CourseModel course = courseRepository.findById(courseId).orElseThrow();
        hw.setCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(HomeworkDto.from(homeworkService.createHomework(hw)));
    }

    // === ОБНОВИТЬ ===
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ResponseEntity<HomeworkDto> update(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        return homeworkService.getHomeworkById(id)
                .map(existing -> {
                    existing.setTitle((String) data.get("title"));
                    existing.setDescription((String) data.get("description"));
                    existing.setDueDate(LocalDate.parse((String) data.get("dueDate")));
                    if (data.containsKey("teacherId")) {
                        existing.setTeacher(userRepository.findById(Long.valueOf(data.get("teacherId").toString())).orElseThrow());
                    }
                    if (data.containsKey("courseId")) {
                        existing.setCourse(courseRepository.findById(Long.valueOf(data.get("courseId").toString())).orElseThrow());
                    }
                    return ResponseEntity.ok(HomeworkDto.from(homeworkService.createHomework(existing)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // === УДАЛИТЬ ===
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        homeworkService.deleteHomework(id);
        return ResponseEntity.noContent().build();
    }

    // === МОИ ДЗ (СТУДЕНТ) ===
    @GetMapping("/my")
    @PreAuthorize("hasRole('STUDENT')")
    public List<HomeworkDto> getMyHomeworks(Authentication auth) {
        UserModel student = userRepository.findByUsername(auth.getName()).orElseThrow();
        return homeworkService.getHomeworksForStudent(student).stream()
                .map(HomeworkDto::from)
                .toList();
    }

    @PostMapping("/{id}/submit")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<SubmissionDto> submit(
            @PathVariable Long id,
            @RequestParam String answer,
            Authentication auth) {

        SubmissionModel sub = new SubmissionModel();
        sub.setHomework(homeworkRepository.findById(id).orElseThrow());
        sub.setStudent(userRepository.findByUsername(auth.getName()).orElseThrow());
        sub.setAnswerText(answer);
        sub.setSubmittedAt(LocalDateTime.now());

        SubmissionModel saved = submissionService.createSubmission(sub);
        return ResponseEntity.ok(SubmissionDto.from(saved));
    }
}