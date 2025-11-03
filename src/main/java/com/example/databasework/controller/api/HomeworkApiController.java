package com.example.databasework.controller.api;

import com.example.databasework.dto.HomeworkDto;
import com.example.databasework.model.CourseModel;
import com.example.databasework.model.HomeworkModel;
import com.example.databasework.model.UserModel;
import com.example.databasework.repository.CourseRepository;
import com.example.databasework.repository.UserRepository;
import com.example.databasework.service.HomeworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/homeworks")
@RequiredArgsConstructor
public class HomeworkApiController {

    private final HomeworkService homeworkService;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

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

        HomeworkModel saved = homeworkService.createHomework(hw);
        return new ResponseEntity<>(HomeworkDto.from(saved), HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ResponseEntity<HomeworkDto> update(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        return homeworkService.getHomeworkById(id)
                .map(existing -> {
                    existing.setTitle((String) data.get("title"));
                    existing.setDescription((String) data.get("description"));
                    existing.setDueDate(LocalDate.parse((String) data.get("dueDate")));
                    if (data.containsKey("teacherId")) {
                        Long teacherId = Long.valueOf(data.get("teacherId").toString());
                        UserModel teacher = userRepository.findById(teacherId).orElseThrow();
                        existing.setTeacher(teacher);
                    }
                    if (data.containsKey("courseId")) {
                        Long courseId = Long.valueOf(data.get("courseId").toString());
                        CourseModel course = courseRepository.findById(courseId).orElseThrow();
                        existing.setCourse(course);
                    }
                    HomeworkModel updated = homeworkService.createHomework(existing);
                    return ResponseEntity.ok(HomeworkDto.from(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        homeworkService.deleteHomework(id);
        return ResponseEntity.noContent().build();
    }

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
    public ResponseEntity<SubmissionDto> submit(@PathVariable Long id,
                                                @RequestParam String answer,
                                                @RequestParam(required = false) MultipartFile file,
                                                Authentication auth) {
        // Логика сдачи — создай SubmissionModel
        SubmissionModel sub = new SubmissionModel();
        sub.setHomework(homeworkRepository.findById(id).orElseThrow());
        sub.setStudent(userRepository.findByUsername(auth.getName()).orElseThrow());
        sub.setAnswer(answer);
        sub.setSubmittedAt(LocalDateTime.now());
        if (file != null) {
            sub.setFilePath(saveFile(file)); // Свой метод сохранения
        }
        SubmissionModel saved = submissionService.save(sub);
        return ResponseEntity.ok(SubmissionDto.from(saved));
    }
}