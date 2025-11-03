package com.example.databasework.service.impl;

import com.example.databasework.model.ProfileModel;
import com.example.databasework.repository.ProfileRepository;
import com.example.databasework.service.ProfileService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public List<ProfileModel> getAllProfiles() {
        return profileRepository.findAll();
    }

    @Override
    public Optional<ProfileModel> getProfileById(Long id) {
        return profileRepository.findById(id);
    }

    @Override
    public ProfileModel saveProfile(ProfileModel profile) {
        return profileRepository.save(profile);
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }
}
