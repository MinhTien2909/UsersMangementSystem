package com.example.usermanegementsystem.Service;

import com.example.usermanegementsystem.Entity.UsersAccount;

import java.util.List;

public interface UsersAccountService {
    List<UsersAccount> getAll();
    UsersAccount getById(Long id);
    UsersAccount create(UsersAccount usersAccount);
    UsersAccount update(Long id, UsersAccount usersAccount);
    UsersAccount delete(Long id);
}
