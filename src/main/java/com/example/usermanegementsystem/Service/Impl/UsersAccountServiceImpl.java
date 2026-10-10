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

    @Override
    public UsersAccount getById(Long id){
        return usersAccountRepo.findById(id).get();
    }

    @Override
    public UsersAccount create(UsersAccount usersAccount) {
        return usersAccountRepo.save(usersAccount);
    }


    @Override
    public UsersAccount update(Long id ,UsersAccount usersAccount) {
        getById(id);
        usersAccount.setId(id);
        return usersAccountRepo.save(usersAccount);
    }

    @Override
    public UsersAccount delete(Long id) {
        UsersAccount usersAccount = getById(id);
        usersAccountRepo.delete(usersAccount);
        return usersAccount;
    }
}
