package com.example.usermanegementsystem.Service.Impl;

import com.example.usermanegementsystem.Entity.GroupAccount;
import com.example.usermanegementsystem.Repository.GroupAccountRepo;
import com.example.usermanegementsystem.Service.GroupAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupAccountServiceImpl implements GroupAccountService {
    @Autowired
    private GroupAccountRepo groupAccountRepo;

    @Override
    public List<GroupAccount> getAll() {
        return groupAccountRepo.findAll();
    }

    @Override
    public GroupAccount getOne(Long id) {
        return groupAccountRepo.findById(id).get();
    }

    @Override
    public GroupAccount createGroup(GroupAccount groupAccount) {
        return groupAccountRepo.save(groupAccount);
    }

    @Override
    public GroupAccount updateGroup(Long id, GroupAccount groupAccount) {
        getOne(id);
        groupAccount.setId(id);
        return groupAccountRepo.save(groupAccount);
    }

    @Override
    public GroupAccount deleteGroup(Long id) {
        GroupAccount groupAccount = getOne(id);
        groupAccountRepo.deleteById(id);
        return groupAccount;
    }
}
