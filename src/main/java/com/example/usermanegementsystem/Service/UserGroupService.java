package com.example.usermanegementsystem.Service;

import com.example.usermanegementsystem.Entity.UserGroup;
import com.example.usermanegementsystem.dto.Request.UserGroupCreateReq;

import java.util.List;

public interface UserGroupService {
    List<UserGroup> getUserGroup();
    UserGroup addUserToGroup(Long userId, Long groupId);
    void deleteUserFromGroup(UserGroupCreateReq request);
}
