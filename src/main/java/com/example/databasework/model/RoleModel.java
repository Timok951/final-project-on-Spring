package com.example.databasework.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "roles")
public class RoleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    // Список пользователей с этой ролью (One-to-Many)
    @OneToMany(mappedBy = "role")
    private List<UserModel> users;

    public RoleModel() {}
    public RoleModel(String name) { this.name = name; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<UserModel> getUsers() { return users; }
    public void setUsers(List<UserModel> users) { this.users = users; }
}
