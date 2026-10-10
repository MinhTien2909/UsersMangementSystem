package com.example.usermanegementsystem.Service.Impl;

import com.example.usermanegementsystem.Repository.GroupAccountRepo;
import com.example.usermanegementsystem.Repository.UserGroupRepo;
import com.example.usermanegementsystem.Repository.UsersAccountRepo;
import com.example.usermanegementsystem.Service.UserGroupService;
import org.springframework.beans.factory.annotation.Autowired;

public class UserGroupServiceImpl extends UserGroupService {

    @Autowired
    private UserGroupRepo userGroupRepo;

    @Autowired
    private UsersAccountRepo userAccountRepo;

    @Autowired
    private GroupAccountRepo groupAccountRepo;
}
