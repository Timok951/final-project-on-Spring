package com.example.databasework.service;

import com.example.databasework.model.ProfileModel;
import java.util.List;
import java.util.Optional;

public interface ProfileService {
    List<ProfileModel> getAllProfiles();
    Optional<ProfileModel> getProfileById(Long id);
    ProfileModel saveProfile(ProfileModel profile);
    void deleteProfile(Long id);
}
