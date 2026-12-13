package com.example.usermanegementsystem.Repository;

import com.example.usermanegementsystem.Entity.UsersAccount;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.User;

import java.time.LocalDate;
import java.util.List;

public interface UsersAccountRepo extends JpaRepository<UsersAccount, Long>, JpaSpecificationExecutor<UsersAccount> {
    //@Modifying
    //@Query("DELETE FROM user_account where name = :nameParameter")
    @Query(value = "select id from users_account order by id limit :pageSize offset :offsetValue", nativeQuery = true)
    List<UsersAccount> getAllByPage( Integer pageSize, Integer offsetValue);

    Optional<UsersAccount> findByUsername(String username);
}