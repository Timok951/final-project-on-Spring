package com.example.databasework.service;

import com.example.databasework.model.GroupModel;
import java.util.List;
import java.util.Optional;

public interface GroupService {
    List<GroupModel> getAllGroups();
    Optional<GroupModel> getGroupById(Long id);
    GroupModel saveGroup(GroupModel group);
    void deleteGroup(Long id);
}
