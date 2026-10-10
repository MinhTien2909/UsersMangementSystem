package com.example.usermanegementsystem.Repository;

import com.example.usermanegementsystem.Entity.UsersAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserGroupRepo extends JpaRepository<UsersAccount, Long> {
}
