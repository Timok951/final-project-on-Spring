package com.example.databasework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "users")
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String username;

    @NotBlank
    private String password;

    @Email
    @NotBlank
    private String email;

    private boolean enabled = true;

    // Теперь у пользователя одна роль
    @ManyToOne
    @JoinColumn(name = "role_id")  // FK к roles
    private RoleModel role;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private GroupModel group;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private ProfileModel profile;

    @OneToMany(mappedBy = "teacher")
    private List<HomeworkModel> createdHomeworks;

    @ManyToMany(mappedBy = "assignedStudents")
    private Set<HomeworkModel> assignedHomeworks;

    @OneToMany(mappedBy = "student")
    private List<SubmissionModel> submissions;
}
