package com.example.usermanegementsystem.Repository;

import com.example.usermanegementsystem.Entity.UserGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserGroupRepo extends JpaRepository<UserGroup, Long> {
    boolean existsByUserAccountIdAndGroupAccountId(Long userId, Long groupId);
    Optional<UserGroup> findByUserAccountIdAndGroupAccountId(Long userId, Long groupId);
}
