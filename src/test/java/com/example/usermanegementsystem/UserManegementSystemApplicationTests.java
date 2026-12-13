package com.example.usermanegementsystem;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Service.UsersAccountService;
import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class UserManegementSystemApplicationTests {

    @Autowired
    private UsersAccountService usersAccountService;

    @Test
    void testFilterByName() {
        List<UsersAccount> result = usersAccountService.filter("An", null, null, null, null);
        Assertions.assertNotNull(result);
        System.out.println("Filter by name 'An': " + result.size() + " records found");
    }

    @Test
    void testFilterByGenderAndStatus() {
        List<UsersAccount> result = usersAccountService.filter(null, null, null, Gender.MALE, Status.ACTIVE);
        Assertions.assertNotNull(result);
        System.out.println("Filter MALE & ACTIVE: " + result.size() + " records found");
    }
}
