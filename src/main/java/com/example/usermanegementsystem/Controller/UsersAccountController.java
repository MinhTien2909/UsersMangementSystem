package com.example.usermanegementsystem.Controller;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Service.UsersAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UsersAccountController {
    private final UsersAccountService usersAccountService;

    @GetMapping("/all-user-account")
    public ResponseEntity<List<UsersAccount>> getAll(){
        List<UsersAccount> list =usersAccountService.getAll();
        return ResponseEntity.ok(list);
    }

}
