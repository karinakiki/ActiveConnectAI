package com.connect.active.service.implementation;

import com.connect.active.repo.GroupRepository;
import com.connect.active.service.interface_.GroupService_;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupService implements GroupService_ {
    @Autowired
    GroupRepository groupRepository;
    @Override
    public boolean isMember(Long id, String user) {
        return groupRepository.isMember(id, user);
    }
}
