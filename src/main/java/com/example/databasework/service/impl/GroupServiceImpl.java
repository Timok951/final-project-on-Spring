package com.example.databasework.service.impl;

import com.example.databasework.model.GroupModel;
import com.example.databasework.repository.GroupRepository;
import com.example.databasework.service.GroupService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public List<GroupModel> getAllGroups() {
        return groupRepository.findAll();
    }

    @Override
    public Optional<GroupModel> getGroupById(Long id) {
        return groupRepository.findById(id);
    }

    @Override
    public GroupModel saveGroup(GroupModel group) {
        return groupRepository.save(group);
    }

    @Override
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}
