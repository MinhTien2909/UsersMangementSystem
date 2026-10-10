package com.example.usermanegementsystem.Service;

import com.example.usermanegementsystem.Entity.GroupAccount;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface GroupAccountService {
    List<GroupAccount> getAll();
    GroupAccount getOne(Long id);
    GroupAccount createGroup(GroupAccount groupAccount);
    GroupAccount updateGroup(Long id, GroupAccount groupAccount);
    GroupAccount deleteGroup(Long id);
}
