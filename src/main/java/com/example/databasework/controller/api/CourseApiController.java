package com.example.databasework.controller.api;

import com.example.databasework.dto.CourseDto;
import com.example.databasework.model.CourseModel;
import com.example.databasework.model.DepartmentModel;
import com.example.databasework.repository.DepartmentRepository;
import com.example.databasework.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseApiController {

    private final CourseService courseService;
    private final DepartmentRepository departmentRepository;

    @GetMapping
    public List<CourseDto> getAllCourses() {
        return courseService.getAllCourses().stream()
                .map(c -> new CourseDto(
                        c.getId(),
                        c.getTitle(),
                        c.getDepartment() != null ? c.getDepartment().getName() : "NONE"
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> getById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(CourseDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<CourseDto> create(@RequestBody Map<String, Object> data) {
        CourseModel course = new CourseModel();
        course.setTitle((String) data.get("title"));
        course.setDescription((String) data.get("description"));

        Long deptId = Long.valueOf(data.get("departmentId").toString());
        DepartmentModel dept = departmentRepository.findById(deptId).orElseThrow();
        course.setDepartment(dept);

        CourseModel saved = courseService.saveCourse(course);
        return new ResponseEntity<>(CourseDto.from(saved), HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<CourseDto> update(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        return courseService.getCourseById(id)
                .map(existing -> {
                    existing.setTitle((String) data.get("title"));
                    existing.setDescription((String) data.get("description"));
                    if (data.containsKey("departmentId")) {
                        Long deptId = Long.valueOf(data.get("departmentId").toString());
                        DepartmentModel dept = departmentRepository.findById(deptId).orElseThrow();
                        existing.setDepartment(dept);
                    }
                    CourseModel updated = courseService.saveCourse(existing);
                    return ResponseEntity.ok(CourseDto.from(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
