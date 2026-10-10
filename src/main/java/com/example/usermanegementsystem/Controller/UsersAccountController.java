package com.example.usermanegementsystem.Controller;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Service.UsersAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UsersAccountController {
    private final UsersAccountService usersAccountService;

    @GetMapping
    public ResponseEntity<List<UsersAccount>> getAll(){
        List<UsersAccount> list = usersAccountService.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("{id}")
    public ResponseEntity<UsersAccount> getById(@PathVariable Long id){
        return ResponseEntity.ok(usersAccountService.getById(id));
    }

    @PostMapping
    public ResponseEntity<UsersAccount> create(@RequestBody UsersAccount usersAccount){
        return ResponseEntity.ok(usersAccountService.create(usersAccount));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsersAccount> update(@PathVariable Long id ,@RequestBody UsersAccount usersAccount){
        return ResponseEntity.ok(usersAccountService.update(id , usersAccount));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<UsersAccount> delete(@PathVariable Long id){
        return ResponseEntity.ok(usersAccountService.delete(id));
    }
}

