package com.example.databasework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;



@Getter
@Setter
@Entity
@Table(name = "homeworks")
public class HomeworkModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDate dueDate;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private UserModel teacher;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private CourseModel course;

    @ManyToMany
    @JoinTable(
            name = "homework_students",
            joinColumns = @JoinColumn(name = "homework_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private Set<UserModel> assignedStudents;

    @OneToMany(mappedBy = "homework")
    private Set<SubmissionModel> submissions;

    // Getters и setters
}
