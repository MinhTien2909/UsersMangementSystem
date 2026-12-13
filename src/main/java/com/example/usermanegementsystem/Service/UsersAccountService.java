package com.example.usermanegementsystem.Service;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import com.example.usermanegementsystem.dto.Request.ChangePasswordRequest;
import com.example.usermanegementsystem.dto.Request.UserAccountFilter;
import com.example.usermanegementsystem.dto.Request.UserCreateReq;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

public interface UsersAccountService {
    List<UsersAccount> getAll(Integer pageNumber, Integer pageSize);
    UsersAccount getById(Long id);
    UsersAccount create(UsersAccount userAccount);
    UsersAccount update(Long id, UsersAccount usersAccount);
    List<UsersAccount> filter(String name, String birthDate, String email, Gender gender, Status status);
    Boolean changePassword(ChangePasswordRequest changePasswordRequest);
    void delete(Long id);

}
