package com.example.usermanegementsystem.Service.Impl;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Repository.UsersAccountRepo;
import com.example.usermanegementsystem.Service.UsersAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersAccountServiceImpl implements UsersAccountService {

    @Autowired
    private UsersAccountRepo usersAccountRepo;

    @Override
    public List<UsersAccount> getAll(){
        return usersAccountRepo.findAll();
    }
}
