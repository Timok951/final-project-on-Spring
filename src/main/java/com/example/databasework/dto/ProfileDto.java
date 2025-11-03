package com.example.databasework.dto;

import com.example.databasework.model.ProfileModel;
import com.example.databasework.model.UserModel;

public record ProfileDto(
        Long id,
        String firstName,
        String lastName,
        String username,
        String email
) {
    public static ProfileDto from(ProfileModel p) {
        UserModel u = p.getUser();
        String firstName = p.getAddress() != null && p.getAddress().contains(" ")
                ? p.getAddress().split(" ")[0]
                : "Имя";
        String lastName = p.getAddress() != null && p.getAddress().contains(" ")
                ? p.getAddress().split(" ", 2)[1]
                : "Фамилия";

        return new ProfileDto(
                p.getId(),
                firstName,
                lastName,
                u != null ? u.getUsername() : "—",
                u != null ? u.getEmail() : "—"
        );
    }
}