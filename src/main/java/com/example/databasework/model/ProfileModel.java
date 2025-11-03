package com.example.databasework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "profiles")
public class ProfileModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 200)
    private String address;

    @Size(max = 20)
    private String phone;

    private String city;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserModel user;

    // Getters и setters
}
