package com.example.databasework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "submissions")
public class SubmissionModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "homework_id")
    private HomeworkModel homework;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private UserModel student;

    @Size(max = 5000)
    private String answerText;

    private String fileUrl;

    private LocalDateTime submittedAt = LocalDateTime.now();

    private Integer grade;

}
